// File generated from our OpenAPI spec
package com.stripe.model.v2.core;

import com.google.gson.annotations.SerializedName;
import com.stripe.model.StripeObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * The result of an Account tax information requirements update. This does not indicate that tax
 * information collection is complete.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class AccountTaxInformationRequirementsUpdateResult extends StripeObject {
  /**
   * Has the value {@code true} if the object exists in live mode or the value {@code false} if the
   * object exists in test mode.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.core.account_tax_information_requirements_update_result}.
   */
  @SerializedName("object")
  String object;

  /**
   * Whether the update completed successfully. This does not indicate that tax information
   * collection is complete.
   */
  @SerializedName("success")
  Boolean success;
}
