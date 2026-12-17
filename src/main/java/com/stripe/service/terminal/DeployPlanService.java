// File generated from our OpenAPI spec
package com.stripe.service.terminal;

import com.google.gson.reflect.TypeToken;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeCollection;
import com.stripe.model.terminal.DeployPlan;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.ApiService;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.net.StripeResponseGetter;
import com.stripe.param.terminal.DeployPlanActivateParams;
import com.stripe.param.terminal.DeployPlanAdvanceParams;
import com.stripe.param.terminal.DeployPlanCreateParams;
import com.stripe.param.terminal.DeployPlanListParams;
import com.stripe.param.terminal.DeployPlanPauseParams;
import com.stripe.param.terminal.DeployPlanRetrieveParams;

public final class DeployPlanService extends ApiService {
  public DeployPlanService(StripeResponseGetter responseGetter) {
    super(responseGetter);
  }

  /** Returns a list of {@code DeployPlan} objects. */
  public StripeCollection<DeployPlan> list(DeployPlanListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }
  /** Returns a list of {@code DeployPlan} objects. */
  public StripeCollection<DeployPlan> list(RequestOptions options) throws StripeException {
    return list((DeployPlanListParams) null, options);
  }
  /** Returns a list of {@code DeployPlan} objects. */
  public StripeCollection<DeployPlan> list() throws StripeException {
    return list((DeployPlanListParams) null, (RequestOptions) null);
  }
  /** Returns a list of {@code DeployPlan} objects. */
  public StripeCollection<DeployPlan> list(DeployPlanListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, new TypeToken<StripeCollection<DeployPlan>>() {}.getType());
  }
  /** Creates a new {@code DeployPlan} object. */
  public DeployPlan create(DeployPlanCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }
  /** Creates a new {@code DeployPlan} object. */
  public DeployPlan create(DeployPlanCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/terminal/deploy_plans";
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeployPlan.class);
  }
  /** Retrieve a {@code DeployPlan} object. */
  public DeployPlan retrieve(String deployPlan, DeployPlanRetrieveParams params)
      throws StripeException {
    return retrieve(deployPlan, params, (RequestOptions) null);
  }
  /** Retrieve a {@code DeployPlan} object. */
  public DeployPlan retrieve(String deployPlan, RequestOptions options) throws StripeException {
    return retrieve(deployPlan, (DeployPlanRetrieveParams) null, options);
  }
  /** Retrieve a {@code DeployPlan} object. */
  public DeployPlan retrieve(String deployPlan) throws StripeException {
    return retrieve(deployPlan, (DeployPlanRetrieveParams) null, (RequestOptions) null);
  }
  /** Retrieve a {@code DeployPlan} object. */
  public DeployPlan retrieve(
      String deployPlan, DeployPlanRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s", ApiResource.urlEncodeId(deployPlan));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeployPlan.class);
  }
  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(String deployPlan, DeployPlanActivateParams params)
      throws StripeException {
    return activate(deployPlan, params, (RequestOptions) null);
  }
  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(String deployPlan, RequestOptions options) throws StripeException {
    return activate(deployPlan, (DeployPlanActivateParams) null, options);
  }
  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(String deployPlan) throws StripeException {
    return activate(deployPlan, (DeployPlanActivateParams) null, (RequestOptions) null);
  }
  /** Moving {@code DeployPlan} to activated state. */
  public DeployPlan activate(
      String deployPlan, DeployPlanActivateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s/activate", ApiResource.urlEncodeId(deployPlan));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeployPlan.class);
  }
  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(String deployPlan, DeployPlanAdvanceParams params)
      throws StripeException {
    return advance(deployPlan, params, (RequestOptions) null);
  }
  /** Advancing progress {@code DeployPlan} object to next rollout stage. */
  public DeployPlan advance(
      String deployPlan, DeployPlanAdvanceParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s/advance", ApiResource.urlEncodeId(deployPlan));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeployPlan.class);
  }
  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(String deployPlan, DeployPlanPauseParams params) throws StripeException {
    return pause(deployPlan, params, (RequestOptions) null);
  }
  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(String deployPlan, RequestOptions options) throws StripeException {
    return pause(deployPlan, (DeployPlanPauseParams) null, options);
  }
  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(String deployPlan) throws StripeException {
    return pause(deployPlan, (DeployPlanPauseParams) null, (RequestOptions) null);
  }
  /** Moving {@code DeployPlan} to paused state. */
  public DeployPlan pause(String deployPlan, DeployPlanPauseParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/terminal/deploy_plans/%s/pause", ApiResource.urlEncodeId(deployPlan));
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return this.request(request, DeployPlan.class);
  }
}
