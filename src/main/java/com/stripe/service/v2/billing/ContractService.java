// File generated from our OpenAPI spec
package com.stripe.service.v2.billing;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.AlreadyExistsException;
import com.stripe.exception.CannotProceedException;
import com.stripe.exception.RateLimitException;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.DeletedObject;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.billing.Contract;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.billing.ContractActivateParams;
import com.stripe.param.v2.billing.ContractCancelParams;
import com.stripe.param.v2.billing.ContractCreateParams;
import com.stripe.param.v2.billing.ContractListParams;
import com.stripe.param.v2.billing.ContractRetrieveParams;
import com.stripe.param.v2.billing.ContractUpdateParams;

public final class ContractService extends ApiService {
  public ContractService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /**
   * Returns a list of your contracts, with the most recently created contracts first. To get the
   * contracts of one customer, pass the customer's ID in {@code customer}. By default, the response
   * doesn't contain the terms or billing settings of the contracts. To get them, pass {@code terms}
   * or {@code billing_settings} in the {@code include} parameter.
   */
  public StripeCollection<Contract> list(ContractListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /**
   * Returns a list of your contracts, with the most recently created contracts first. To get the
   * contracts of one customer, pass the customer's ID in {@code customer}. By default, the response
   * doesn't contain the terms or billing settings of the contracts. To get them, pass {@code terms}
   * or {@code billing_settings} in the {@code include} parameter.
   */
  public StripeCollection<Contract> list(RequestOptions options) throws StripeException {
    return list((ContractListParams) null, options);
  }
  /**
   * Returns a list of your contracts, with the most recently created contracts first. To get the
   * contracts of one customer, pass the customer's ID in {@code customer}. By default, the response
   * doesn't contain the terms or billing settings of the contracts. To get them, pass {@code terms}
   * or {@code billing_settings} in the {@code include} parameter.
   */
  public StripeCollection<Contract> list() throws StripeException {
    return list((ContractListParams) null, (RequestOptions) null);
  }
  /**
   * Returns a list of your contracts, with the most recently created contracts first. To get the
   * contracts of one customer, pass the customer's ID in {@code customer}. By default, the response
   * doesn't contain the terms or billing settings of the contracts. To get them, pass {@code terms}
   * or {@code billing_settings} in the {@code include} parameter.
   */
  public StripeCollection<Contract> list(ContractListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/billing/contracts";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<Contract>>() {}.getType());
  }
  /**
   * Creates a contract in {@code draft} status. A contract records what you agreed to sell a
   * customer: which prices they pay, how much, and for how long. You describe the agreement with
   * {@code terms}, and each term is one part of the deal. For example, a contract can have three
   * terms: a {@code recurring_price} term that bills 50 seats of a monthly price for one year, a
   * {@code scheduled_fee} term that bills a one-time setup fee, and a {@code pricing_override} term
   * of type {@code multiply} that gives the customer 20% off for the first three months. A draft
   * contract doesn't bill the customer. You can review it, change it, or delete it. When it's
   * ready, activate it to start billing.
   */
  public Contract create(ContractCreateParams params)
      throws StripeException, AlreadyExistsException {
    return create(params, (RequestOptions) null);
  }
  /**
   * Creates a contract in {@code draft} status. A contract records what you agreed to sell a
   * customer: which prices they pay, how much, and for how long. You describe the agreement with
   * {@code terms}, and each term is one part of the deal. For example, a contract can have three
   * terms: a {@code recurring_price} term that bills 50 seats of a monthly price for one year, a
   * {@code scheduled_fee} term that bills a one-time setup fee, and a {@code pricing_override} term
   * of type {@code multiply} that gives the customer 20% off for the first three months. A draft
   * contract doesn't bill the customer. You can review it, change it, or delete it. When it's
   * ready, activate it to start billing.
   */
  public Contract create(ContractCreateParams params, RequestOptions options)
      throws StripeException, AlreadyExistsException {
    String path = "/v2/billing/contracts";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, Contract.class);
  }
  /**
   * Permanently deletes a contract. You can delete a contract only when its status is {@code
   * draft}. You can't undo this. To stop billing an {@code active} contract, cancel it instead.
   */
  public DeletedObject delete(String id)
      throws StripeException, RateLimitException, CannotProceedException {
    return delete(id, (RequestOptions) null);
  }
  /**
   * Permanently deletes a contract. You can delete a contract only when its status is {@code
   * draft}. You can't undo this. To stop billing an {@code active} contract, cancel it instead.
   */
  public DeletedObject delete(String id, RequestOptions options)
      throws StripeException, RateLimitException, CannotProceedException {
    String path = String.format("/v2/billing/contracts/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, null, options);
    return this.request(request, DeletedObject.class);
  }
  /**
   * Retrieves a contract by its ID. By default, the response doesn't contain the contract's terms.
   * To get them, pass {@code terms} in the {@code include} parameter.
   */
  public Contract retrieve(String id, ContractRetrieveParams params) throws StripeException {
    return retrieve(id, params, (RequestOptions) null);
  }
  /**
   * Retrieves a contract by its ID. By default, the response doesn't contain the contract's terms.
   * To get them, pass {@code terms} in the {@code include} parameter.
   */
  public Contract retrieve(String id, RequestOptions options) throws StripeException {
    return retrieve(id, (ContractRetrieveParams) null, options);
  }
  /**
   * Retrieves a contract by its ID. By default, the response doesn't contain the contract's terms.
   * To get them, pass {@code terms} in the {@code include} parameter.
   */
  public Contract retrieve(String id) throws StripeException {
    return retrieve(id, (ContractRetrieveParams) null, (RequestOptions) null);
  }
  /**
   * Retrieves a contract by its ID. By default, the response doesn't contain the contract's terms.
   * To get them, pass {@code terms} in the {@code include} parameter.
   */
  public Contract retrieve(String id, ContractRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v2/billing/contracts/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, Contract.class);
  }
  /**
   * Updates a {@code draft} or {@code active} contract. You can change the contract's details (such
   * as {@code metadata} or {@code billing_settings}) and change its terms with {@code actions}. For
   * example, you can add a recurring price term, change a seat quantity, or end a pricing override
   * term early. Stripe applies all actions in one request together: if one action fails, Stripe
   * applies none of them. Updating a term is more limited than adding one. You can change some
   * attributes of a term but not others. For example, you can change the {@code quantity} of a
   * {@code recurring_price} term, but not its {@code price}. For details, see {@code update_term}.
   * Stripe prorates changes to an {@code active} contract. You can't update a contract that is
   * {@code ended} or {@code canceled}.
   */
  public Contract update(String id, ContractUpdateParams params)
      throws StripeException, RateLimitException, AlreadyExistsException, CannotProceedException {
    return update(id, params, (RequestOptions) null);
  }
  /**
   * Updates a {@code draft} or {@code active} contract. You can change the contract's details (such
   * as {@code metadata} or {@code billing_settings}) and change its terms with {@code actions}. For
   * example, you can add a recurring price term, change a seat quantity, or end a pricing override
   * term early. Stripe applies all actions in one request together: if one action fails, Stripe
   * applies none of them. Updating a term is more limited than adding one. You can change some
   * attributes of a term but not others. For example, you can change the {@code quantity} of a
   * {@code recurring_price} term, but not its {@code price}. For details, see {@code update_term}.
   * Stripe prorates changes to an {@code active} contract. You can't update a contract that is
   * {@code ended} or {@code canceled}.
   */
  public Contract update(String id, RequestOptions options)
      throws StripeException, RateLimitException, AlreadyExistsException, CannotProceedException {
    return update(id, (ContractUpdateParams) null, options);
  }
  /**
   * Updates a {@code draft} or {@code active} contract. You can change the contract's details (such
   * as {@code metadata} or {@code billing_settings}) and change its terms with {@code actions}. For
   * example, you can add a recurring price term, change a seat quantity, or end a pricing override
   * term early. Stripe applies all actions in one request together: if one action fails, Stripe
   * applies none of them. Updating a term is more limited than adding one. You can change some
   * attributes of a term but not others. For example, you can change the {@code quantity} of a
   * {@code recurring_price} term, but not its {@code price}. For details, see {@code update_term}.
   * Stripe prorates changes to an {@code active} contract. You can't update a contract that is
   * {@code ended} or {@code canceled}.
   */
  public Contract update(String id)
      throws StripeException, RateLimitException, AlreadyExistsException, CannotProceedException {
    return update(id, (ContractUpdateParams) null, (RequestOptions) null);
  }
  /**
   * Updates a {@code draft} or {@code active} contract. You can change the contract's details (such
   * as {@code metadata} or {@code billing_settings}) and change its terms with {@code actions}. For
   * example, you can add a recurring price term, change a seat quantity, or end a pricing override
   * term early. Stripe applies all actions in one request together: if one action fails, Stripe
   * applies none of them. Updating a term is more limited than adding one. You can change some
   * attributes of a term but not others. For example, you can change the {@code quantity} of a
   * {@code recurring_price} term, but not its {@code price}. For details, see {@code update_term}.
   * Stripe prorates changes to an {@code active} contract. You can't update a contract that is
   * {@code ended} or {@code canceled}.
   */
  public Contract update(String id, ContractUpdateParams params, RequestOptions options)
      throws StripeException, RateLimitException, AlreadyExistsException, CannotProceedException {
    String path = String.format("/v2/billing/contracts/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, Contract.class);
  }
  /**
   * Activates a {@code draft} contract so that it starts billing the customer. After activation,
   * the contract status changes to {@code active} and Stripe creates invoices on the schedule that
   * the contract's terms define. You can only activate a contract in {@code draft} status, and the
   * contract must have at least one {@code recurring_price} or {@code scheduled_fee} term.
   */
  public Contract activate(String id, ContractActivateParams params)
      throws StripeException, RateLimitException, CannotProceedException {
    return activate(id, params, (RequestOptions) null);
  }
  /**
   * Activates a {@code draft} contract so that it starts billing the customer. After activation,
   * the contract status changes to {@code active} and Stripe creates invoices on the schedule that
   * the contract's terms define. You can only activate a contract in {@code draft} status, and the
   * contract must have at least one {@code recurring_price} or {@code scheduled_fee} term.
   */
  public Contract activate(String id, RequestOptions options)
      throws StripeException, RateLimitException, CannotProceedException {
    return activate(id, (ContractActivateParams) null, options);
  }
  /**
   * Activates a {@code draft} contract so that it starts billing the customer. After activation,
   * the contract status changes to {@code active} and Stripe creates invoices on the schedule that
   * the contract's terms define. You can only activate a contract in {@code draft} status, and the
   * contract must have at least one {@code recurring_price} or {@code scheduled_fee} term.
   */
  public Contract activate(String id)
      throws StripeException, RateLimitException, CannotProceedException {
    return activate(id, (ContractActivateParams) null, (RequestOptions) null);
  }
  /**
   * Activates a {@code draft} contract so that it starts billing the customer. After activation,
   * the contract status changes to {@code active} and Stripe creates invoices on the schedule that
   * the contract's terms define. You can only activate a contract in {@code draft} status, and the
   * contract must have at least one {@code recurring_price} or {@code scheduled_fee} term.
   */
  public Contract activate(String id, ContractActivateParams params, RequestOptions options)
      throws StripeException, RateLimitException, CannotProceedException {
    String path = String.format("/v2/billing/contracts/%s/activate", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, Contract.class);
  }
  /**
   * Cancels an {@code active} contract. The contract status changes to {@code canceled}, and the
   * contract stops billing. By default, Stripe prorates partial service periods when the
   * cancellation takes effect. For example, it credits the unused part of a period that the
   * customer already paid for. Use {@code proration_behavior} to turn off proration for the whole
   * contract or for specific terms.
   */
  public Contract cancel(String id, ContractCancelParams params)
      throws StripeException, RateLimitException, CannotProceedException {
    return cancel(id, params, (RequestOptions) null);
  }
  /**
   * Cancels an {@code active} contract. The contract status changes to {@code canceled}, and the
   * contract stops billing. By default, Stripe prorates partial service periods when the
   * cancellation takes effect. For example, it credits the unused part of a period that the
   * customer already paid for. Use {@code proration_behavior} to turn off proration for the whole
   * contract or for specific terms.
   */
  public Contract cancel(String id, RequestOptions options)
      throws StripeException, RateLimitException, CannotProceedException {
    return cancel(id, (ContractCancelParams) null, options);
  }
  /**
   * Cancels an {@code active} contract. The contract status changes to {@code canceled}, and the
   * contract stops billing. By default, Stripe prorates partial service periods when the
   * cancellation takes effect. For example, it credits the unused part of a period that the
   * customer already paid for. Use {@code proration_behavior} to turn off proration for the whole
   * contract or for specific terms.
   */
  public Contract cancel(String id)
      throws StripeException, RateLimitException, CannotProceedException {
    return cancel(id, (ContractCancelParams) null, (RequestOptions) null);
  }
  /**
   * Cancels an {@code active} contract. The contract status changes to {@code canceled}, and the
   * contract stops billing. By default, Stripe prorates partial service periods when the
   * cancellation takes effect. For example, it credits the unused part of a period that the
   * customer already paid for. Use {@code proration_behavior} to turn off proration for the whole
   * contract or for specific terms.
   */
  public Contract cancel(String id, ContractCancelParams params, RequestOptions options)
      throws StripeException, RateLimitException, CannotProceedException {
    String path = String.format("/v2/billing/contracts/%s/cancel", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, Contract.class);
  }

  public com.stripe.service.v2.billing.contracts.TermService terms() {
    return new com.stripe.service.v2.billing.contracts.TermService(this.getResponseGetter());
  }
}
