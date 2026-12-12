// File generated from our OpenAPI spec
package com.stripe.service.v2.billing.contracts;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.billing.ContractTerm;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.billing.contracts.TermListContractTermsParams;

public final class TermService extends ApiService {
  public TermService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /**
   * Returns the terms of a contract. To list only one kind of term, set {@code type}. For example,
   * set {@code type} to {@code pricing_override} to list only the pricing override terms.
   */
  public StripeCollection<ContractTerm> listContractTerms(
      String contractId, TermListContractTermsParams params) throws StripeException {
    return listContractTerms(contractId, params, (RequestOptions) null);
  }
  /**
   * Returns the terms of a contract. To list only one kind of term, set {@code type}. For example,
   * set {@code type} to {@code pricing_override} to list only the pricing override terms.
   */
  public StripeCollection<ContractTerm> listContractTerms(String contractId, RequestOptions options)
      throws StripeException {
    return listContractTerms(contractId, (TermListContractTermsParams) null, options);
  }
  /**
   * Returns the terms of a contract. To list only one kind of term, set {@code type}. For example,
   * set {@code type} to {@code pricing_override} to list only the pricing override terms.
   */
  public StripeCollection<ContractTerm> listContractTerms(String contractId)
      throws StripeException {
    return listContractTerms(contractId, (TermListContractTermsParams) null, (RequestOptions) null);
  }
  /**
   * Returns the terms of a contract. To list only one kind of term, set {@code type}. For example,
   * set {@code type} to {@code pricing_override} to list only the pricing override terms.
   */
  public StripeCollection<ContractTerm> listContractTerms(
      String contractId, TermListContractTermsParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v2/billing/contracts/%s/terms", ApiResource.urlEncodeId(contractId));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<ContractTerm>>() {}.getType());
  }
  /** Retrieves a term of a contract by its ID. */
  public ContractTerm retrieveContractTerm(String contractId, String id) throws StripeException {
    return retrieveContractTerm(contractId, id, (RequestOptions) null);
  }
  /** Retrieves a term of a contract by its ID. */
  public ContractTerm retrieveContractTerm(String contractId, String id, RequestOptions options)
      throws StripeException {
    String path =
        String.format(
            "/v2/billing/contracts/%s/terms/%s",
            ApiResource.urlEncodeId(contractId), ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, null, options);
    return this.request(request, ContractTerm.class);
  }

  public com.stripe.service.v2.billing.contracts.terms.QuantityChangeService quantityChanges() {
    return new com.stripe.service.v2.billing.contracts.terms.QuantityChangeService(
        this.getResponseGetter());
  }
}
