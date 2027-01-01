// File generated from our OpenAPI spec
package com.stripe.service.v2.data;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.v2.StripeCollection;
import com.stripe.model.v2.data.ReportRun;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.v2.data.ReportRunCreateParams;
import com.stripe.param.v2.data.ReportRunListParams;
import com.stripe.param.v2.data.ReportRunRetrieveParams;

public final class ReportRunService extends ApiService {
  public ReportRunService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /**
   * Returns a list of {@code ReportRun} objects created through the API, most recent first. Listed
   * {@code ReportRun} objects don't include {@code result} or {@code sql}. Retrieve a {@code
   * ReportRun} to access them. Returns a {@code 404} error if {@code report} doesn't match an
   * existing {@code Report}.
   */
  public StripeCollection<ReportRun> list(ReportRunListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /**
   * Returns a list of {@code ReportRun} objects created through the API, most recent first. Listed
   * {@code ReportRun} objects don't include {@code result} or {@code sql}. Retrieve a {@code
   * ReportRun} to access them. Returns a {@code 404} error if {@code report} doesn't match an
   * existing {@code Report}.
   */
  public StripeCollection<ReportRun> list(RequestOptions options) throws StripeException {
    return list((ReportRunListParams) null, options);
  }
  /**
   * Returns a list of {@code ReportRun} objects created through the API, most recent first. Listed
   * {@code ReportRun} objects don't include {@code result} or {@code sql}. Retrieve a {@code
   * ReportRun} to access them. Returns a {@code 404} error if {@code report} doesn't match an
   * existing {@code Report}.
   */
  public StripeCollection<ReportRun> list() throws StripeException {
    return list((ReportRunListParams) null, (RequestOptions) null);
  }
  /**
   * Returns a list of {@code ReportRun} objects created through the API, most recent first. Listed
   * {@code ReportRun} objects don't include {@code result} or {@code sql}. Retrieve a {@code
   * ReportRun} to access them. Returns a {@code 404} error if {@code report} doesn't match an
   * existing {@code Report}.
   */
  public StripeCollection<ReportRun> list(ReportRunListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/data/report_runs";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<ReportRun>>() {}.getType());
  }
  /**
   * Initiates the generation of a {@code ReportRun} based on the specified {@code Report} and
   * caller-provided parameters. Returns a {@code ReportRun} object which can be used to track the
   * progress and retrieve the results of the report.
   */
  public ReportRun create(ReportRunCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /**
   * Initiates the generation of a {@code ReportRun} based on the specified {@code Report} and
   * caller-provided parameters. Returns a {@code ReportRun} object which can be used to track the
   * progress and retrieve the results of the report.
   */
  public ReportRun create(ReportRunCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v2/data/report_runs";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, ReportRun.class);
  }
  /**
   * Fetches the current state and details of a previously created {@code ReportRun}. If the {@code
   * ReportRun} has succeeded, the endpoint provides details for how to retrieve the results.
   * Returns a {@code 404} error if the {@code ReportRun} doesn't exist or its retention period has
   * ended.
   */
  public ReportRun retrieve(String id, ReportRunRetrieveParams params) throws StripeException {
    return retrieve(id, params, (RequestOptions) null);
  }
  /**
   * Fetches the current state and details of a previously created {@code ReportRun}. If the {@code
   * ReportRun} has succeeded, the endpoint provides details for how to retrieve the results.
   * Returns a {@code 404} error if the {@code ReportRun} doesn't exist or its retention period has
   * ended.
   */
  public ReportRun retrieve(String id, RequestOptions options) throws StripeException {
    return retrieve(id, (ReportRunRetrieveParams) null, options);
  }
  /**
   * Fetches the current state and details of a previously created {@code ReportRun}. If the {@code
   * ReportRun} has succeeded, the endpoint provides details for how to retrieve the results.
   * Returns a {@code 404} error if the {@code ReportRun} doesn't exist or its retention period has
   * ended.
   */
  public ReportRun retrieve(String id) throws StripeException {
    return retrieve(id, (ReportRunRetrieveParams) null, (RequestOptions) null);
  }
  /**
   * Fetches the current state and details of a previously created {@code ReportRun}. If the {@code
   * ReportRun} has succeeded, the endpoint provides details for how to retrieve the results.
   * Returns a {@code 404} error if the {@code ReportRun} doesn't exist or its retention period has
   * ended.
   */
  public ReportRun retrieve(String id, ReportRunRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v2/data/report_runs/%s", ApiResource.urlEncodeId(id));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, ReportRun.class);
  }
}
