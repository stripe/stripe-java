package com.stripe.net;

import com.stripe.exception.StripeException;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeObject;
import com.stripe.model.StripeObjectInterface;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.core.Event;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Map;

/**
 * Applies a default context and suppresses inherited account scoping without replacing the
 * underlying requestor. Explicit request options retain their usual precedence.
 *
 * <p>For internal SDK use.
 */
public final class ContextScopedStripeResponseGetter implements StripeResponseGetter {
  private final StripeResponseGetter delegate;
  private final String stripeContext;
  private final Authenticator eventAuthenticator;

  private ContextScopedStripeResponseGetter(
      StripeResponseGetter delegate, String stripeContext, Authenticator eventAuthenticator) {
    this.delegate = delegate;
    this.stripeContext = stripeContext;
    this.eventAuthenticator = eventAuthenticator;
  }

  /**
   * Creates a getter with replacement context/account defaults, retaining the original requestor.
   */
  public static ContextScopedStripeResponseGetter withStripeContext(
      StripeResponseGetter delegate, String stripeContext) {
    if (delegate instanceof ContextScopedStripeResponseGetter) {
      ContextScopedStripeResponseGetter scoped = (ContextScopedStripeResponseGetter) delegate;
      return new ContextScopedStripeResponseGetter(
          scoped.delegate, stripeContext, scoped.eventAuthenticator);
    }
    return new ContextScopedStripeResponseGetter(delegate, stripeContext, null);
  }

  static void bindEventAuthenticator(
      StripeObject resource, StripeResponseGetter getter, RequestOptions options) {
    if (options == null || options.getAuthenticator() == null) {
      return;
    }
    if (getter instanceof ContextScopedStripeResponseGetter) {
      getter = ((ContextScopedStripeResponseGetter) getter).delegate;
    }
    Authenticator authenticator = options.getAuthenticator();
    if (resource instanceof Event) {
      bindEventAuthenticator((Event) resource, getter, authenticator);
    } else if (resource instanceof StripeCollection<?>) {
      StripeCollection<?> collection = (StripeCollection<?>) resource;
      if (collection.getData() != null) {
        for (StripeObjectInterface item : collection.getData()) {
          if (item instanceof Event) {
            bindEventAuthenticator((Event) item, getter, authenticator);
          }
        }
      }
    }
  }

  private static void bindEventAuthenticator(
      Event event, StripeResponseGetter getter, Authenticator authenticator) {
    event.setResponseGetter(
        new ContextScopedStripeResponseGetter(getter, event.getContext(), authenticator));
  }

  /** Returns the scoped default context, including null when the context is cleared. */
  public String getStripeContext() {
    return stripeContext;
  }

  private <T extends RequestOptions.RequestOptionsBuilder> T scope(T builder) {
    if (builder.getStripeContext() == null) {
      // An empty context explicitly clears the delegate's default context during merging.
      builder.setStripeContext(stripeContext == null ? "" : stripeContext);
    }
    builder.stripeAccountSuppressed = true;
    if (eventAuthenticator != null && builder.getAuthenticator() == null) {
      builder.setAuthenticator(eventAuthenticator);
    }
    return builder;
  }

  private RequestOptions scope(RequestOptions options) {
    return scope(options == null ? RequestOptions.builder() : options.toBuilderFullCopy()).build();
  }

  private RawRequestOptions scope(RawRequestOptions options) {
    return scope(options == null ? RawRequestOptions.builder() : options.toBuilderFullCopy())
        .build();
  }

  private <T extends StripeObject> T retainScope(T resource, RequestOptions options) {
    if (resource instanceof StripeActiveObject) {
      // The event authenticator is only for the related-object fetch. Keep its context
      // on the fetched resource without changing the credential default for instance methods.
      StripeResponseGetter retained =
          eventAuthenticator == null
              ? this
              : new ContextScopedStripeResponseGetter(delegate, stripeContext, null);
      ((StripeActiveObject) resource).setResponseGetter(retained);
      bindEventAuthenticator(resource, retained, options);
    }
    return resource;
  }

  @Override
  @SuppressWarnings("TypeParameterUnusedInFormals")
  public <T extends StripeObject> T request(ApiRequest request, Type typeToken)
      throws StripeException {
    return retainScope(
        delegate.request(request.withOptions(scope(request.getOptions())), typeToken),
        request.getOptions());
  }

  @Override
  public InputStream requestStream(ApiRequest request) throws StripeException {
    return delegate.requestStream(request.withOptions(scope(request.getOptions())));
  }

  @Override
  public StripeResponse rawRequest(RawApiRequest request) throws StripeException {
    return delegate.rawRequest(request.withOptions(scope(request.getOptions())));
  }

  @Override
  @SuppressWarnings({"TypeParameterUnusedInFormals", "deprecation"})
  public <T extends StripeObject> T request(
      BaseAddress baseAddress,
      ApiResource.RequestMethod method,
      String path,
      Map<String, Object> params,
      Type typeToken,
      RequestOptions options,
      ApiMode apiMode)
      throws StripeException {
    return retainScope(
        delegate.request(baseAddress, method, path, params, typeToken, scope(options), apiMode),
        options);
  }

  @Override
  @SuppressWarnings("deprecation")
  public InputStream requestStream(
      BaseAddress baseAddress,
      ApiResource.RequestMethod method,
      String path,
      Map<String, Object> params,
      RequestOptions options,
      ApiMode apiMode)
      throws StripeException {
    return delegate.requestStream(baseAddress, method, path, params, scope(options), apiMode);
  }

  @Override
  public void validateRequestOptions(RequestOptions options) {
    delegate.validateRequestOptions(scope(options));
  }
}
