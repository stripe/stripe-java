package com.stripe.net;

import com.stripe.exception.StripeException;
import com.stripe.model.StripeActiveObject;
import com.stripe.model.StripeCollectionInterface;
import com.stripe.model.StripeObject;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/** Defaults for requests made by an object returned from an earlier request. */
final class RequestScopedStripeResponseGetter implements StripeResponseGetter {
  private final transient StripeResponseGetter delegate;
  private final transient Authenticator authenticator;
  private final String stripeAccount;
  private final boolean stripeAccountSuppressed;
  private final String stripeContext;

  private RequestScopedStripeResponseGetter(StripeResponseGetter delegate, RequestOptions options) {
    this.delegate = delegate;
    this.authenticator = options.getAuthenticator();
    this.stripeAccount = options.getStripeAccount();
    this.stripeAccountSuppressed = options.isStripeAccountSuppressed();
    this.stripeContext = options.getStripeContext();
  }

  StripeResponseGetter getDelegate() {
    return delegate;
  }

  static void bind(StripeObject resource, StripeResponseGetter getter, RequestOptions options) {
    if (!(resource instanceof StripeActiveObject)) {
      return;
    }

    StripeActiveObject active = (StripeActiveObject) resource;
    if (options == null
        || (options.getAuthenticator() == null
            && options.getStripeAccount() == null
            && !options.isStripeAccountSuppressed()
            && options.getStripeContext() == null)) {
      return;
    }

    List<?> items;
    if (resource instanceof StripeCollectionInterface<?>) {
      items = ((StripeCollectionInterface<?>) resource).getData();
    } else if (resource instanceof com.stripe.model.v2.StripeCollection<?>) {
      items = ((com.stripe.model.v2.StripeCollection<?>) resource).getData();
    } else {
      active.setResponseGetter(new RequestScopedStripeResponseGetter(getter, options));
      return;
    }

    // Collections choose the options for each page. Only the items inherit that page's defaults.
    if (items != null && !items.isEmpty()) {
      StripeResponseGetter itemGetter = new RequestScopedStripeResponseGetter(getter, options);
      for (Object item : items) {
        active.trySetResponseGetter(item, itemGetter);
      }
    }
  }

  private <T extends RequestOptions.RequestOptionsBuilder> T inherit(T builder) {
    if (builder.getAuthenticator() == null) {
      builder.setAuthenticator(authenticator);
    }
    if (builder.getStripeAccount() == null && !builder.stripeAccountSuppressed) {
      builder.setStripeAccount(stripeAccount);
      builder.stripeAccountSuppressed = stripeAccountSuppressed;
    }
    if (builder.getStripeContext() == null) {
      builder.setStripeContext(stripeContext);
    }
    return builder;
  }

  RequestOptions inherit(RequestOptions options) {
    return inherit(options == null ? RequestOptions.builder() : options.toBuilderFullCopy())
        .build();
  }

  @Override
  @SuppressWarnings("TypeParameterUnusedInFormals")
  public <T extends StripeObject> T request(ApiRequest request, Type typeToken)
      throws StripeException {
    return delegate.request(request.withOptions(inherit(request.getOptions())), typeToken);
  }

  @Override
  public InputStream requestStream(ApiRequest request) throws StripeException {
    return delegate.requestStream(request.withOptions(inherit(request.getOptions())));
  }

  @Override
  public StripeResponse rawRequest(RawApiRequest request) throws StripeException {
    RawRequestOptions options = request.getOptions();
    return delegate.rawRequest(
        request.withOptions(
            inherit(options == null ? RawRequestOptions.builder() : options.toBuilderFullCopy())
                .build()));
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
    return delegate.request(
        baseAddress, method, path, params, typeToken, inherit(options), apiMode);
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
    return delegate.requestStream(baseAddress, method, path, params, inherit(options), apiMode);
  }

  @Override
  public void validateRequestOptions(RequestOptions options) {
    delegate.validateRequestOptions(inherit(options));
  }
}
