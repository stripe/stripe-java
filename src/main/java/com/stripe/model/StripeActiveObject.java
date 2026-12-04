package com.stripe.model;

import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import java.util.function.Consumer;

/**
 * Represents a {@code StripeObject} that has properties or method that can make HTTP requests.
 * Examples: - list that can retrieve next page - event that can fetch associated object
 */
public interface StripeActiveObject {
  /**
   * Method is used by the containing object or {@code StripeResponseGetter} implementations to set
   * the {@code StripeResponseGetter} instance used to make further requests.
   *
   * @param responseGetter the {@code StripeResponseGetter} instance to use for making further
   *     requests.
   */
  default void setResponseGetter(StripeResponseGetter responseGetter) {
    forEachActiveChild(child -> child.setResponseGetter(responseGetter));
  }

  /** Sets request defaults from the request that returned this object. For internal SDK use. */
  default void setDefaultRequestOptions(RequestOptions options) {}

  /** Visits request-capable children of this object. For internal SDK use. */
  default void forEachActiveChild(Consumer<StripeActiveObject> visitor) {}

  /** Visits an active child if present. For internal SDK use. */
  default void visitActiveChild(Object object, Consumer<StripeActiveObject> visitor) {
    if (object instanceof StripeActiveObject) {
      visitor.accept((StripeActiveObject) object);
    }
  }

  /**
   * Calls {@code setResponseGetter} on the {@code object} if it's supported.
   *
   * @param object the object to set the {@code StripeResponseGetter} for.
   * @param responseGetter the {@code StripeResponseGetter} instance to use for making further
   *     requests.
   */
  default void trySetResponseGetter(Object object, StripeResponseGetter responseGetter) {
    if (object instanceof StripeActiveObject) {
      ((StripeActiveObject) object).setResponseGetter(responseGetter);
    }
  }
}
