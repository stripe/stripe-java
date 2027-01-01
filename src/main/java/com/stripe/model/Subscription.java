// File generated from our OpenAPI spec
package com.stripe.model;

import com.google.gson.annotations.SerializedName;
import com.stripe.exception.StripeException;
import com.stripe.model.billing.FeedbackOption;
import com.stripe.model.testhelpers.TestClock;
import com.stripe.net.ApiRequest;
import com.stripe.net.ApiRequestParams;
import com.stripe.net.ApiResource;
import com.stripe.net.BaseAddress;
import com.stripe.net.RequestOptions;
import com.stripe.param.SubscriptionCancelParams;
import com.stripe.param.SubscriptionCreateParams;
import com.stripe.param.SubscriptionListParams;
import com.stripe.param.SubscriptionMigrateParams;
import com.stripe.param.SubscriptionPauseParams;
import com.stripe.param.SubscriptionResumeParams;
import com.stripe.param.SubscriptionRetrieveParams;
import com.stripe.param.SubscriptionSearchParams;
import com.stripe.param.SubscriptionUpdateParams;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Subscriptions allow you to charge a customer on a recurring basis.
 *
 * <p>Related guide: <a href="https://docs.stripe.com/billing/subscriptions/creating">Creating
 * subscriptions</a>
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Subscription extends ApiResource implements HasId, MetadataStore<Subscription> {
  /** ID of the Connect Application that created the subscription. */
  @SerializedName("application")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Application> application;

  /**
   * A non-negative decimal between 0 and 100, with at most two decimal places. This represents the
   * percentage of the subscription invoice total that will be transferred to the application
   * owner's Stripe account.
   */
  @SerializedName("application_fee_percent")
  BigDecimal applicationFeePercent;

  @SerializedName("automatic_tax")
  AutomaticTax automaticTax;

  /**
   * The reference point that aligns future <a
   * href="https://docs.stripe.com/subscriptions/billing-cycle">billing cycle</a> dates. It sets the
   * day of week for {@code week} intervals, the day of month for {@code month} and {@code year}
   * intervals, and the month of year for {@code year} intervals. The timestamp is in UTC format.
   */
  @SerializedName("billing_cycle_anchor")
  Long billingCycleAnchor;

  /** The fixed values used to calculate the {@code billing_cycle_anchor}. */
  @SerializedName("billing_cycle_anchor_config")
  BillingCycleAnchorConfig billingCycleAnchorConfig;

  /**
   * The Billing Group which controls the timing of recurring invoice generation for this
   * subscription.If unset, the subscription will bill according to its own configured schedule and
   * create its own invoices.If set, this subscription will be billed by the cadence instead,
   * potentially sharing invoices with the other subscriptions linked to that Cadence.
   */
  @SerializedName("billing_group")
  String billingGroup;

  /** The billing mode of the subscription. */
  @SerializedName("billing_mode")
  BillingMode billingMode;

  /** Billing schedules for this subscription. */
  @SerializedName("billing_schedules")
  List<Subscription.BillingSchedule> billingSchedules;

  /**
   * Define thresholds at which an invoice will be sent, and the subscription advanced to a new
   * billing period.
   */
  @SerializedName("billing_thresholds")
  BillingThresholds billingThresholds;

  /** A date in the future at which the subscription will automatically get canceled. */
  @SerializedName("cancel_at")
  Long cancelAt;

  /**
   * Whether this subscription will (if {@code status=active}) or did (if {@code status=canceled})
   * cancel at the end of the current billing period.
   */
  @SerializedName("cancel_at_period_end")
  Boolean cancelAtPeriodEnd;

  /**
   * If the subscription has been canceled, the date of that cancellation. If the subscription was
   * canceled with {@code cancel_at_period_end}, {@code canceled_at} will reflect the time of the
   * most recent update request, not the end of the subscription period when the subscription is
   * automatically moved to a canceled state.
   */
  @SerializedName("canceled_at")
  Long canceledAt;

  /** Details about why this subscription was cancelled. */
  @SerializedName("cancellation_details")
  CancellationDetails cancellationDetails;

  /** Details about collection issues that require attention on this subscription. */
  @SerializedName("collection_details")
  CollectionDetails collectionDetails;

  /**
   * Either {@code charge_automatically}, or {@code send_invoice}. When charging automatically,
   * Stripe will attempt to pay this subscription at the end of the cycle using the default source
   * attached to the customer. When sending an invoice, Stripe will email your customer an invoice
   * with payment instructions and mark the subscription as {@code active}.
   *
   * <p>One of {@code charge_automatically}, or {@code send_invoice}.
   */
  @SerializedName("collection_method")
  String collectionMethod;

  /** Time at which the object was created. Measured in seconds since the Unix epoch. */
  @SerializedName("created")
  Long created;

  /**
   * Three-letter <a href="https://www.iso.org/iso-4217-currency-codes.html">ISO currency code</a>,
   * in lowercase. Must be a <a href="https://stripe.com/docs/currencies">supported currency</a>.
   */
  @SerializedName("currency")
  String currency;

  /** ID of the customer who owns the subscription. */
  @SerializedName("customer")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Customer> customer;

  /** ID of the account representing the customer who owns the subscription. */
  @SerializedName("customer_account")
  String customerAccount;

  /**
   * Number of days a customer has to pay invoices generated by this subscription. This value will
   * be {@code null} for subscriptions where {@code collection_method=charge_automatically}.
   */
  @SerializedName("days_until_due")
  Long daysUntilDue;

  /**
   * ID of the default payment method for the subscription. It must belong to the customer
   * associated with the subscription. This takes precedence over {@code default_source}. If neither
   * are set, invoices will use the customer's <a
   * href="https://docs.stripe.com/api/customers/object#customer_object-invoice_settings-default_payment_method">invoice_settings.default_payment_method</a>
   * or <a
   * href="https://docs.stripe.com/api/customers/object#customer_object-default_source">default_source</a>.
   */
  @SerializedName("default_payment_method")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<PaymentMethod> defaultPaymentMethod;

  /**
   * ID of the default payment source for the subscription. It must belong to the customer
   * associated with the subscription and be in a chargeable state. If {@code
   * default_payment_method} is also set, {@code default_payment_method} will take precedence. If
   * neither are set, invoices will use the customer's <a
   * href="https://docs.stripe.com/api/customers/object#customer_object-invoice_settings-default_payment_method">invoice_settings.default_payment_method</a>
   * or <a
   * href="https://docs.stripe.com/api/customers/object#customer_object-default_source">default_source</a>.
   */
  @SerializedName("default_source")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<PaymentSource> defaultSource;

  /**
   * The tax rates that will apply to any subscription item that does not have {@code tax_rates}
   * set. Invoices created will have their {@code default_tax_rates} populated from the
   * subscription.
   */
  @SerializedName("default_tax_rates")
  List<TaxRate> defaultTaxRates;

  /**
   * The subscription's description, meant to be displayable to the customer. Use this field to
   * optionally store an explanation of the subscription for rendering in Stripe surfaces and
   * certain local payment methods UIs.
   */
  @SerializedName("description")
  String description;

  /**
   * The discounts applied to the subscription. Subscription item discounts are applied before
   * subscription discounts. Use {@code expand[]=discounts} to expand each discount.
   */
  @SerializedName("discounts")
  List<ExpandableField<Discount>> discounts;

  /** If the subscription has ended, the date the subscription ended. */
  @SerializedName("ended_at")
  Long endedAt;

  /** Unique identifier for the object. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  @SerializedName("invoice_settings")
  InvoiceSettings invoiceSettings;

  /** List of subscription items, each with an attached price. */
  @SerializedName("items")
  SubscriptionItemCollection items;

  /** Details of the most recent price migration that failed for the subscription. */
  @SerializedName("last_price_migration_error")
  LastPriceMigrationError lastPriceMigrationError;

  /**
   * The most recent invoice this subscription has generated over its lifecycle (for example, when
   * it cycles or is updated).
   *
   * <p>If the latest invoice is revised using invoice revisions, then the revised invoice will be
   * attached as the latest invoice when it is finalized.
   */
  @SerializedName("latest_invoice")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Invoice> latestInvoice;

  /**
   * If the object exists in live mode, the value is {@code true}. Otherwise, the value is {@code
   * false}, including for objects in a sandbox.
   */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * Settings for Managed Payments for this Subscription and resulting <a
   * href="https://stripe.com/api/invoices/object">Invoices</a> and <a
   * href="https://stripe.com/api/payment_intents/object">PaymentIntents</a>.
   */
  @SerializedName("managed_payments")
  ManagedPayments managedPayments;

  /**
   * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
   * to an object. This can be useful for storing additional information about the object in a
   * structured format.
   */
  @Getter(onMethod_ = {@Override})
  @SerializedName("metadata")
  Map<String, String> metadata;

  /**
   * Specifies the approximate timestamp on which any pending invoice items will be billed according
   * to the schedule provided at {@code pending_invoice_item_interval}.
   */
  @SerializedName("next_pending_invoice_item_invoice")
  Long nextPendingInvoiceItemInvoice;

  /**
   * String representing the object's type. Objects of the same type share the same value.
   *
   * <p>Equal to {@code subscription}.
   */
  @SerializedName("object")
  String object;

  /**
   * The account (if any) the charge was made on behalf of for charges associated with this
   * subscription. See the <a
   * href="https://docs.stripe.com/connect/subscriptions#on-behalf-of">Connect documentation</a> for
   * details.
   */
  @SerializedName("on_behalf_of")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<Account> onBehalfOf;

  /**
   * If specified, payment collection for this subscription will be paused. Note that the
   * subscription status will be unchanged and will not be updated to {@code paused}. Learn more
   * about <a href="https://docs.stripe.com/billing/subscriptions/pause-payment">pausing
   * collection</a>.
   */
  @SerializedName("pause_collection")
  PauseCollection pauseCollection;

  /** Payment settings passed on to invoices created by the subscription. */
  @SerializedName("payment_settings")
  PaymentSettings paymentSettings;

  /**
   * Specifies an interval for how often to bill for any pending invoice items. It is analogous to
   * calling <a href="https://stripe.com/api/invoices/create">Create an invoice</a> for the given
   * subscription at the specified interval.
   */
  @SerializedName("pending_invoice_item_interval")
  PendingInvoiceItemInterval pendingInvoiceItemInterval;

  /**
   * You can use this <a href="https://docs.stripe.com/api/setup_intents">SetupIntent</a> to collect
   * user authentication when creating a subscription without immediate payment or updating a
   * subscription's payment method, allowing you to optimize for off-session payments. Learn more in
   * the <a
   * href="https://docs.stripe.com/billing/migration/strong-customer-authentication#scenario-2">SCA
   * Migration Guide</a>.
   */
  @SerializedName("pending_setup_intent")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<SetupIntent> pendingSetupIntent;

  /**
   * If specified, <a href="https://docs.stripe.com/billing/subscriptions/pending-updates">pending
   * updates</a> that will be applied to the subscription once the {@code latest_invoice} has been
   * paid.
   */
  @SerializedName("pending_update")
  PendingUpdate pendingUpdate;

  /** Time period and invoice for a Subscription billed in advance. */
  @SerializedName("prebilling")
  Prebilling prebilling;

  @SerializedName("presentment_details")
  PresentmentDetails presentmentDetails;

  /** The schedule attached to the subscription. */
  @SerializedName("schedule")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<SubscriptionSchedule> schedule;

  /**
   * Date when the subscription was first created. The date might differ from the {@code created}
   * date due to backdating.
   */
  @SerializedName("start_date")
  Long startDate;

  /**
   * Possible values are {@code incomplete}, {@code incomplete_expired}, {@code trialing}, {@code
   * active}, {@code past_due}, {@code canceled}, {@code unpaid}, or {@code paused}.
   *
   * <p>For {@code collection_method=charge_automatically} a subscription moves into {@code
   * incomplete} if the initial payment attempt fails. A subscription in this status can only have
   * metadata and default_source updated. Once the first invoice is paid, the subscription moves
   * into an {@code active} status. If the first invoice is not paid within 23 hours, the
   * subscription transitions to {@code incomplete_expired}. This is a terminal status, the open
   * invoice will be voided and no further invoices will be generated.
   *
   * <p>A subscription that is currently in a trial period is {@code trialing} and moves to {@code
   * active} when the trial period is over.
   *
   * <p>A subscription can enter a {@code paused} status in several ways, including <a
   * href="https://docs.stripe.com/billing/subscriptions/trials/free-trials#create-free-trials-without-payment">when
   * a trial ends without a payment method</a> or when you pause it using the <a
   * href="https://docs.stripe.com/api/subscriptions/pause">pause endpoint</a>. A {@code paused}
   * subscription doesn't advance to a new billing period or generate invoices until it resumes. The
   * {@code paused} status is different from <a
   * href="https://docs.stripe.com/billing/subscriptions/pause-payment">pausing collection</a>,
   * which still generates invoices and leaves the subscription's status unchanged.
   *
   * <p>If subscription {@code collection_method=charge_automatically}, it becomes {@code past_due}
   * when payment is required but cannot be paid (due to failed payment or awaiting additional user
   * actions). Once Stripe has exhausted all payment retry attempts, the subscription will become
   * {@code canceled} or {@code unpaid} (depending on your subscriptions settings).
   *
   * <p>If subscription {@code collection_method=send_invoice} it becomes {@code past_due} when its
   * invoice is not paid by the due date, and {@code canceled} or {@code unpaid} if it is still not
   * paid by an additional deadline after that. Note that when a subscription has a status of {@code
   * unpaid}, no subsequent invoices will be attempted (invoices will be created, but then
   * immediately automatically closed). After receiving updated payment information from a customer,
   * you may choose to reopen and pay their closed invoices.
   *
   * <p>One of {@code active}, {@code canceled}, {@code incomplete}, {@code incomplete_expired},
   * {@code past_due}, {@code paused}, {@code trialing}, or {@code unpaid}.
   */
  @SerializedName("status")
  String status;

  /** Describes changes to the subscription's status. */
  @SerializedName("status_details")
  StatusDetails statusDetails;

  /** ID of the test clock this subscription belongs to. */
  @SerializedName("test_clock")
  @Getter(lombok.AccessLevel.NONE)
  @Setter(lombok.AccessLevel.NONE)
  ExpandableField<TestClock> testClock;

  /**
   * The account (if any) the subscription's payments will be attributed to for tax reporting, and
   * where funds from each payment will be transferred to for each of the subscription's invoices.
   */
  @SerializedName("transfer_data")
  TransferData transferData;

  /** If the subscription has a trial, the end of that trial. */
  @SerializedName("trial_end")
  Long trialEnd;

  /** Settings related to subscription trials. */
  @SerializedName("trial_settings")
  TrialSettings trialSettings;

  /** If the subscription has a trial, the beginning of that trial. */
  @SerializedName("trial_start")
  Long trialStart;

  /** Get ID of expandable {@code application} object. */
  public String getApplication() {
    return (this.application != null) ? this.application.getId() : null;
  }

  public void setApplication(String id) {
    this.application = ApiResource.setExpandableFieldId(id, this.application);
  }

  /** Get expanded {@code application}. */
  public Application getApplicationObject() {
    return (this.application != null) ? this.application.getExpanded() : null;
  }

  public void setApplicationObject(Application expandableObject) {
    this.application = new ExpandableField<Application>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code customer} object. */
  public String getCustomer() {
    return (this.customer != null) ? this.customer.getId() : null;
  }

  public void setCustomer(String id) {
    this.customer = ApiResource.setExpandableFieldId(id, this.customer);
  }

  /** Get expanded {@code customer}. */
  public Customer getCustomerObject() {
    return (this.customer != null) ? this.customer.getExpanded() : null;
  }

  public void setCustomerObject(Customer expandableObject) {
    this.customer = new ExpandableField<Customer>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code defaultPaymentMethod} object. */
  public String getDefaultPaymentMethod() {
    return (this.defaultPaymentMethod != null) ? this.defaultPaymentMethod.getId() : null;
  }

  public void setDefaultPaymentMethod(String id) {
    this.defaultPaymentMethod = ApiResource.setExpandableFieldId(id, this.defaultPaymentMethod);
  }

  /** Get expanded {@code defaultPaymentMethod}. */
  public PaymentMethod getDefaultPaymentMethodObject() {
    return (this.defaultPaymentMethod != null) ? this.defaultPaymentMethod.getExpanded() : null;
  }

  public void setDefaultPaymentMethodObject(PaymentMethod expandableObject) {
    this.defaultPaymentMethod =
        new ExpandableField<PaymentMethod>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code defaultSource} object. */
  public String getDefaultSource() {
    return (this.defaultSource != null) ? this.defaultSource.getId() : null;
  }

  public void setDefaultSource(String id) {
    this.defaultSource = ApiResource.setExpandableFieldId(id, this.defaultSource);
  }

  /** Get expanded {@code defaultSource}. */
  public PaymentSource getDefaultSourceObject() {
    return (this.defaultSource != null) ? this.defaultSource.getExpanded() : null;
  }

  public void setDefaultSourceObject(PaymentSource expandableObject) {
    this.defaultSource =
        new ExpandableField<PaymentSource>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code latestInvoice} object. */
  public String getLatestInvoice() {
    return (this.latestInvoice != null) ? this.latestInvoice.getId() : null;
  }

  public void setLatestInvoice(String id) {
    this.latestInvoice = ApiResource.setExpandableFieldId(id, this.latestInvoice);
  }

  /** Get expanded {@code latestInvoice}. */
  public Invoice getLatestInvoiceObject() {
    return (this.latestInvoice != null) ? this.latestInvoice.getExpanded() : null;
  }

  public void setLatestInvoiceObject(Invoice expandableObject) {
    this.latestInvoice = new ExpandableField<Invoice>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code onBehalfOf} object. */
  public String getOnBehalfOf() {
    return (this.onBehalfOf != null) ? this.onBehalfOf.getId() : null;
  }

  public void setOnBehalfOf(String id) {
    this.onBehalfOf = ApiResource.setExpandableFieldId(id, this.onBehalfOf);
  }

  /** Get expanded {@code onBehalfOf}. */
  public Account getOnBehalfOfObject() {
    return (this.onBehalfOf != null) ? this.onBehalfOf.getExpanded() : null;
  }

  public void setOnBehalfOfObject(Account expandableObject) {
    this.onBehalfOf = new ExpandableField<Account>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code pendingSetupIntent} object. */
  public String getPendingSetupIntent() {
    return (this.pendingSetupIntent != null) ? this.pendingSetupIntent.getId() : null;
  }

  public void setPendingSetupIntent(String id) {
    this.pendingSetupIntent = ApiResource.setExpandableFieldId(id, this.pendingSetupIntent);
  }

  /** Get expanded {@code pendingSetupIntent}. */
  public SetupIntent getPendingSetupIntentObject() {
    return (this.pendingSetupIntent != null) ? this.pendingSetupIntent.getExpanded() : null;
  }

  public void setPendingSetupIntentObject(SetupIntent expandableObject) {
    this.pendingSetupIntent =
        new ExpandableField<SetupIntent>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code schedule} object. */
  public String getSchedule() {
    return (this.schedule != null) ? this.schedule.getId() : null;
  }

  public void setSchedule(String id) {
    this.schedule = ApiResource.setExpandableFieldId(id, this.schedule);
  }

  /** Get expanded {@code schedule}. */
  public SubscriptionSchedule getScheduleObject() {
    return (this.schedule != null) ? this.schedule.getExpanded() : null;
  }

  public void setScheduleObject(SubscriptionSchedule expandableObject) {
    this.schedule =
        new ExpandableField<SubscriptionSchedule>(expandableObject.getId(), expandableObject);
  }

  /** Get ID of expandable {@code testClock} object. */
  public String getTestClock() {
    return (this.testClock != null) ? this.testClock.getId() : null;
  }

  public void setTestClock(String id) {
    this.testClock = ApiResource.setExpandableFieldId(id, this.testClock);
  }

  /** Get expanded {@code testClock}. */
  public TestClock getTestClockObject() {
    return (this.testClock != null) ? this.testClock.getExpanded() : null;
  }

  public void setTestClockObject(TestClock expandableObject) {
    this.testClock = new ExpandableField<TestClock>(expandableObject.getId(), expandableObject);
  }

  /** Get IDs of expandable {@code discounts} object list. */
  public List<String> getDiscounts() {
    return (this.discounts != null)
        ? this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList())
        : null;
  }

  public void setDiscounts(List<String> ids) {
    if (ids == null) {
      this.discounts = null;
      return;
    }
    if (this.discounts != null
        && this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
      // noop if the ids are equal to what are already present
      return;
    }
    this.discounts =
        (ids != null)
            ? ids.stream()
                .map(id -> new ExpandableField<Discount>(id, null))
                .collect(Collectors.toList())
            : null;
  }

  /** Get expanded {@code discounts}. */
  public List<Discount> getDiscountObjects() {
    return (this.discounts != null)
        ? this.discounts.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
        : null;
  }

  public void setDiscountObjects(List<Discount> objs) {
    this.discounts =
        objs != null
            ? objs.stream()
                .map(x -> new ExpandableField<Discount>(x.getId(), x))
                .collect(Collectors.toList())
            : null;
  }

  /**
   * Cancels a customer’s subscription immediately. The customer won’t be charged again for the
   * subscription. After it’s canceled, the subscription is largely immutable. You can still update
   * its <a href="https://stripe.com/metadata">metadata</a> and {@code cancellation_details}.
   *
   * <p>Pending invoice items are included on a final invoice if you generate one. Otherwise, they
   * remain pending and can be billed on another invoice for the customer. To prevent billing,
   * manually <a href="https://stripe.com/api/invoiceitems/delete">delete</a> them. If you’ve set
   * the subscription to cancel at the end of the period, any pending prorations are also left in
   * place and collected at the end of the period. But if the subscription is set to cancel
   * immediately, pending prorations are removed if {@code invoice_now} and {@code prorate} are both
   * set to false.
   *
   * <p>By default, upon subscription cancellation, Stripe stops automatic collection of all
   * finalized invoices for the customer. This is intended to prevent unexpected payment attempts
   * after the customer has canceled a subscription. However, you can resume automatic collection of
   * the invoices manually after subscription cancellation to have us proceed. Or, you could check
   * for unpaid invoices before allowing the customer to cancel the subscription at all.
   */
  public Subscription cancel() throws StripeException {
    return cancel((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Cancels a customer’s subscription immediately. The customer won’t be charged again for the
   * subscription. After it’s canceled, the subscription is largely immutable. You can still update
   * its <a href="https://stripe.com/metadata">metadata</a> and {@code cancellation_details}.
   *
   * <p>Pending invoice items are included on a final invoice if you generate one. Otherwise, they
   * remain pending and can be billed on another invoice for the customer. To prevent billing,
   * manually <a href="https://stripe.com/api/invoiceitems/delete">delete</a> them. If you’ve set
   * the subscription to cancel at the end of the period, any pending prorations are also left in
   * place and collected at the end of the period. But if the subscription is set to cancel
   * immediately, pending prorations are removed if {@code invoice_now} and {@code prorate} are both
   * set to false.
   *
   * <p>By default, upon subscription cancellation, Stripe stops automatic collection of all
   * finalized invoices for the customer. This is intended to prevent unexpected payment attempts
   * after the customer has canceled a subscription. However, you can resume automatic collection of
   * the invoices manually after subscription cancellation to have us proceed. Or, you could check
   * for unpaid invoices before allowing the customer to cancel the subscription at all.
   */
  public Subscription cancel(Map<String, Object> params) throws StripeException {
    return cancel(params, (RequestOptions) null);
  }

  /**
   * Cancels a customer’s subscription immediately. The customer won’t be charged again for the
   * subscription. After it’s canceled, the subscription is largely immutable. You can still update
   * its <a href="https://stripe.com/metadata">metadata</a> and {@code cancellation_details}.
   *
   * <p>Pending invoice items are included on a final invoice if you generate one. Otherwise, they
   * remain pending and can be billed on another invoice for the customer. To prevent billing,
   * manually <a href="https://stripe.com/api/invoiceitems/delete">delete</a> them. If you’ve set
   * the subscription to cancel at the end of the period, any pending prorations are also left in
   * place and collected at the end of the period. But if the subscription is set to cancel
   * immediately, pending prorations are removed if {@code invoice_now} and {@code prorate} are both
   * set to false.
   *
   * <p>By default, upon subscription cancellation, Stripe stops automatic collection of all
   * finalized invoices for the customer. This is intended to prevent unexpected payment attempts
   * after the customer has canceled a subscription. However, you can resume automatic collection of
   * the invoices manually after subscription cancellation to have us proceed. Or, you could check
   * for unpaid invoices before allowing the customer to cancel the subscription at all.
   */
  public Subscription cancel(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, params, options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Cancels a customer’s subscription immediately. The customer won’t be charged again for the
   * subscription. After it’s canceled, the subscription is largely immutable. You can still update
   * its <a href="https://stripe.com/metadata">metadata</a> and {@code cancellation_details}.
   *
   * <p>Pending invoice items are included on a final invoice if you generate one. Otherwise, they
   * remain pending and can be billed on another invoice for the customer. To prevent billing,
   * manually <a href="https://stripe.com/api/invoiceitems/delete">delete</a> them. If you’ve set
   * the subscription to cancel at the end of the period, any pending prorations are also left in
   * place and collected at the end of the period. But if the subscription is set to cancel
   * immediately, pending prorations are removed if {@code invoice_now} and {@code prorate} are both
   * set to false.
   *
   * <p>By default, upon subscription cancellation, Stripe stops automatic collection of all
   * finalized invoices for the customer. This is intended to prevent unexpected payment attempts
   * after the customer has canceled a subscription. However, you can resume automatic collection of
   * the invoices manually after subscription cancellation to have us proceed. Or, you could check
   * for unpaid invoices before allowing the customer to cancel the subscription at all.
   */
  public Subscription cancel(SubscriptionCancelParams params) throws StripeException {
    return cancel(params, (RequestOptions) null);
  }

  /**
   * Cancels a customer’s subscription immediately. The customer won’t be charged again for the
   * subscription. After it’s canceled, the subscription is largely immutable. You can still update
   * its <a href="https://stripe.com/metadata">metadata</a> and {@code cancellation_details}.
   *
   * <p>Pending invoice items are included on a final invoice if you generate one. Otherwise, they
   * remain pending and can be billed on another invoice for the customer. To prevent billing,
   * manually <a href="https://stripe.com/api/invoiceitems/delete">delete</a> them. If you’ve set
   * the subscription to cancel at the end of the period, any pending prorations are also left in
   * place and collected at the end of the period. But if the subscription is set to cancel
   * immediately, pending prorations are removed if {@code invoice_now} and {@code prorate} are both
   * set to false.
   *
   * <p>By default, upon subscription cancellation, Stripe stops automatic collection of all
   * finalized invoices for the customer. This is intended to prevent unexpected payment attempts
   * after the customer has canceled a subscription. However, you can resume automatic collection of
   * the invoices manually after subscription cancellation to have us proceed. Or, you could check
   * for unpaid invoices before allowing the customer to cancel the subscription at all.
   */
  public Subscription cancel(SubscriptionCancelParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.DELETE,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Creates a new subscription on an existing customer. Each customer can have up to 500 active or
   * scheduled subscriptions.
   *
   * <p>When you create a subscription with {@code collection_method=charge_automatically}, the
   * first invoice is finalized as part of the request. The {@code payment_behavior} parameter
   * determines the exact behavior of the initial payment.
   *
   * <p>To start subscriptions where the first invoice always begins in a {@code draft} status, use
   * <a
   * href="https://stripe.com/docs/billing/subscriptions/subscription-schedules#managing">subscription
   * schedules</a> instead. Schedules provide the flexibility to model more complex billing
   * configurations that change over time.
   */
  public static Subscription create(Map<String, Object> params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates a new subscription on an existing customer. Each customer can have up to 500 active or
   * scheduled subscriptions.
   *
   * <p>When you create a subscription with {@code collection_method=charge_automatically}, the
   * first invoice is finalized as part of the request. The {@code payment_behavior} parameter
   * determines the exact behavior of the initial payment.
   *
   * <p>To start subscriptions where the first invoice always begins in a {@code draft} status, use
   * <a
   * href="https://stripe.com/docs/billing/subscriptions/subscription-schedules#managing">subscription
   * schedules</a> instead. Schedules provide the flexibility to model more complex billing
   * configurations that change over time.
   */
  public static Subscription create(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/subscriptions";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getGlobalResponseGetter().request(request, Subscription.class);
  }

  /**
   * Creates a new subscription on an existing customer. Each customer can have up to 500 active or
   * scheduled subscriptions.
   *
   * <p>When you create a subscription with {@code collection_method=charge_automatically}, the
   * first invoice is finalized as part of the request. The {@code payment_behavior} parameter
   * determines the exact behavior of the initial payment.
   *
   * <p>To start subscriptions where the first invoice always begins in a {@code draft} status, use
   * <a
   * href="https://stripe.com/docs/billing/subscriptions/subscription-schedules#managing">subscription
   * schedules</a> instead. Schedules provide the flexibility to model more complex billing
   * configurations that change over time.
   */
  public static Subscription create(SubscriptionCreateParams params) throws StripeException {
    return create(params, (RequestOptions) null);
  }

  /**
   * Creates a new subscription on an existing customer. Each customer can have up to 500 active or
   * scheduled subscriptions.
   *
   * <p>When you create a subscription with {@code collection_method=charge_automatically}, the
   * first invoice is finalized as part of the request. The {@code payment_behavior} parameter
   * determines the exact behavior of the initial payment.
   *
   * <p>To start subscriptions where the first invoice always begins in a {@code draft} status, use
   * <a
   * href="https://stripe.com/docs/billing/subscriptions/subscription-schedules#managing">subscription
   * schedules</a> instead. Schedules provide the flexibility to model more complex billing
   * configurations that change over time.
   */
  public static Subscription create(SubscriptionCreateParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/subscriptions";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Subscription.class);
  }

  /** Removes the currently applied discount on a subscription. */
  public Discount deleteDiscount() throws StripeException {
    return deleteDiscount((Map<String, Object>) null, (RequestOptions) null);
  }

  /** Removes the currently applied discount on a subscription. */
  public Discount deleteDiscount(Map<String, Object> params) throws StripeException {
    return deleteDiscount(params, (RequestOptions) null);
  }

  /** Removes the currently applied discount on a subscription. */
  public Discount deleteDiscount(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/discount", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.DELETE, path, params, options);
    return getResponseGetter().request(request, Discount.class);
  }

  /**
   * By default, returns a list of subscriptions that have not been canceled. In order to list
   * canceled subscriptions, specify {@code status=canceled}.
   */
  public static SubscriptionCollection list(Map<String, Object> params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * By default, returns a list of subscriptions that have not been canceled. In order to list
   * canceled subscriptions, specify {@code status=canceled}.
   */
  public static SubscriptionCollection list(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/subscriptions";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, SubscriptionCollection.class);
  }

  /**
   * By default, returns a list of subscriptions that have not been canceled. In order to list
   * canceled subscriptions, specify {@code status=canceled}.
   */
  public static SubscriptionCollection list(SubscriptionListParams params) throws StripeException {
    return list(params, (RequestOptions) null);
  }

  /**
   * By default, returns a list of subscriptions that have not been canceled. In order to list
   * canceled subscriptions, specify {@code status=canceled}.
   */
  public static SubscriptionCollection list(SubscriptionListParams params, RequestOptions options)
      throws StripeException {
    String path = "/v1/subscriptions";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, SubscriptionCollection.class);
  }

  /** Upgrade the billing_mode of an existing subscription. */
  public Subscription migrate(Map<String, Object> params) throws StripeException {
    return migrate(params, (RequestOptions) null);
  }

  /** Upgrade the billing_mode of an existing subscription. */
  public Subscription migrate(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/migrate", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /** Upgrade the billing_mode of an existing subscription. */
  public Subscription migrate(SubscriptionMigrateParams params) throws StripeException {
    return migrate(params, (RequestOptions) null);
  }

  /** Upgrade the billing_mode of an existing subscription. */
  public Subscription migrate(SubscriptionMigrateParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/migrate", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause() throws StripeException {
    return pause((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause(RequestOptions options) throws StripeException {
    return pause((Map<String, Object>) null, options);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause(Map<String, Object> params) throws StripeException {
    return pause(params, (RequestOptions) null);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/pause", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause(SubscriptionPauseParams params) throws StripeException {
    return pause(params, (RequestOptions) null);
  }

  /**
   * Pauses a subscription by transitioning it to the paused status. A paused subscription does not
   * generate invoices and will not advance to new billing periods. The subscription can be resumed
   * later using the resume endpoint. Cannot pause subscriptions with attached schedules.
   */
  public Subscription pause(SubscriptionPauseParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/pause", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume() throws StripeException {
    return resume((Map<String, Object>) null, (RequestOptions) null);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume(RequestOptions options) throws StripeException {
    return resume((Map<String, Object>) null, options);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume(Map<String, Object> params) throws StripeException {
    return resume(params, (RequestOptions) null);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/resume", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume(SubscriptionResumeParams params) throws StripeException {
    return resume(params, (RequestOptions) null);
  }

  /**
   * Initiates resumption of a paused subscription, optionally resetting the billing cycle anchor
   * and creating prorations. Resume is only available for subscriptions that use {@code
   * charge_automatically} collection. If Stripe doesn’t generate a resumption invoice, the
   * subscription becomes {@code active} immediately. When a resumption invoice is generated, Stripe
   * finalizes it immediately. If the invoice is paid or marked uncollectible, the subscription
   * becomes {@code active}. If the invoice is manually voided, the subscription stays {@code
   * paused}. If there is no payment attempt within 23 hours, Stripe voids the invoice and the
   * subscription stays {@code paused}. Learn more about <a
   * href="https://stripe.com/docs/billing/subscriptions/pause#resume-subscriptions">resuming
   * subscriptions</a>.
   */
  public Subscription resume(SubscriptionResumeParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s/resume", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /** Retrieves the subscription with the given ID. */
  public static Subscription retrieve(String subscriptionExposedId) throws StripeException {
    return retrieve(subscriptionExposedId, (Map<String, Object>) null, (RequestOptions) null);
  }

  /** Retrieves the subscription with the given ID. */
  public static Subscription retrieve(String subscriptionExposedId, RequestOptions options)
      throws StripeException {
    return retrieve(subscriptionExposedId, (Map<String, Object>) null, options);
  }

  /** Retrieves the subscription with the given ID. */
  public static Subscription retrieve(
      String subscriptionExposedId, Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(subscriptionExposedId));
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, Subscription.class);
  }

  /** Retrieves the subscription with the given ID. */
  public static Subscription retrieve(
      String subscriptionExposedId, SubscriptionRetrieveParams params, RequestOptions options)
      throws StripeException {
    String path =
        String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(subscriptionExposedId));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, Subscription.class);
  }

  /**
   * Search for subscriptions you’ve previously created using Stripe’s <a
   * href="https://stripe.com/docs/search#search-query-language">Search Query Language</a>. Don’t
   * use search in read-after-write flows where strict consistency is necessary. Under normal
   * operating conditions, data is searchable in less than a minute. Occasionally, propagation of
   * new or updated data can be up to an hour behind during outages. Search functionality is not
   * available to merchants in India.
   */
  public static SubscriptionSearchResult search(Map<String, Object> params) throws StripeException {
    return search(params, (RequestOptions) null);
  }

  /**
   * Search for subscriptions you’ve previously created using Stripe’s <a
   * href="https://stripe.com/docs/search#search-query-language">Search Query Language</a>. Don’t
   * use search in read-after-write flows where strict consistency is necessary. Under normal
   * operating conditions, data is searchable in less than a minute. Occasionally, propagation of
   * new or updated data can be up to an hour behind during outages. Search functionality is not
   * available to merchants in India.
   */
  public static SubscriptionSearchResult search(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = "/v1/subscriptions/search";
    ApiRequest request =
        new ApiRequest(BaseAddress.API, ApiResource.RequestMethod.GET, path, params, options);
    return getGlobalResponseGetter().request(request, SubscriptionSearchResult.class);
  }

  /**
   * Search for subscriptions you’ve previously created using Stripe’s <a
   * href="https://stripe.com/docs/search#search-query-language">Search Query Language</a>. Don’t
   * use search in read-after-write flows where strict consistency is necessary. Under normal
   * operating conditions, data is searchable in less than a minute. Occasionally, propagation of
   * new or updated data can be up to an hour behind during outages. Search functionality is not
   * available to merchants in India.
   */
  public static SubscriptionSearchResult search(SubscriptionSearchParams params)
      throws StripeException {
    return search(params, (RequestOptions) null);
  }

  /**
   * Search for subscriptions you’ve previously created using Stripe’s <a
   * href="https://stripe.com/docs/search#search-query-language">Search Query Language</a>. Don’t
   * use search in read-after-write flows where strict consistency is necessary. Under normal
   * operating conditions, data is searchable in less than a minute. Occasionally, propagation of
   * new or updated data can be up to an hour behind during outages. Search functionality is not
   * available to merchants in India.
   */
  public static SubscriptionSearchResult search(
      SubscriptionSearchParams params, RequestOptions options) throws StripeException {
    String path = "/v1/subscriptions/search";
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        new ApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.GET,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getGlobalResponseGetter().request(request, SubscriptionSearchResult.class);
  }

  /**
   * Updates an existing subscription to match the specified parameters. When changing prices or
   * quantities, we optionally prorate the price we charge next month to make up for any price
   * changes. To preview how the proration is calculated, use the <a
   * href="https://stripe.com/docs/api/invoices/create_preview">create preview</a> endpoint.
   *
   * <p>By default, we prorate subscription changes. For example, if a customer signs up on May 1
   * for a 100 price, they’ll be billed 100 immediately. If on May 15 they switch to a 200 price,
   * then on June 1 they’ll be billed 250 (200 for a renewal of her subscription, plus a 50
   * prorating adjustment for half of the previous month’s 100 difference). Similarly, a downgrade
   * generates a credit that is applied to the next invoice. We also prorate when you make quantity
   * changes. You can also <a
   * href="https://stripe.com/billing/scripts/stripe-authored/proration">use scripts to prorate your
   * billing</a>. To learn more, see <a
   * href="https://stripe.com/billing/subscriptions/prorations">Prorations</a>.
   *
   * <p>Switching prices does not normally change the billing date or generate an immediate charge
   * unless:
   *
   * <p>
   *
   * <ul>
   *   <li>The billing interval is changed (for example, from monthly to yearly).
   *   <li>The subscription moves from free to paid.
   *   <li>A trial starts or ends.
   * </ul>
   *
   * <p>In these cases, we apply a credit for the unused time on the previous price, immediately
   * charge the customer using the new price, and reset the billing date. Learn about how <a
   * href="https://stripe.com/docs/billing/subscriptions/upgrade-downgrade#immediate-payment">Stripe
   * immediately attempts payment for subscription changes</a>.
   *
   * <p>If you want to charge for an upgrade immediately, pass {@code proration_behavior} as {@code
   * always_invoice} to create prorations, automatically invoice the customer for those proration
   * adjustments, and attempt to collect payment. If you pass {@code create_prorations}, the
   * prorations are created but not automatically invoiced. If you want to bill the customer for the
   * prorations before the subscription’s renewal date, you need to manually <a
   * href="https://stripe.com/docs/api/invoices/create">invoice the customer</a>.
   *
   * <p>If you don’t want to prorate, set the {@code proration_behavior} option to {@code none}.
   * With this option, the customer is billed 100 on May 1 and 200 on June 1. Similarly, if you set
   * {@code proration_behavior} to {@code none} when switching between different billing intervals
   * (for example, from monthly to yearly), we don’t generate any credits for the old subscription’s
   * unused time. We still reset the billing date and bill immediately for the new subscription.
   *
   * <p>Updating the quantity on a subscription many times in an hour may result in <a
   * href="https://stripe.com/docs/rate-limits">rate limiting</a>. If you need to bill for a
   * frequently changing quantity, consider integrating <a
   * href="https://stripe.com/docs/billing/subscriptions/usage-based">usage-based billing</a>
   * instead.
   */
  @Override
  public Subscription update(Map<String, Object> params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates an existing subscription to match the specified parameters. When changing prices or
   * quantities, we optionally prorate the price we charge next month to make up for any price
   * changes. To preview how the proration is calculated, use the <a
   * href="https://stripe.com/docs/api/invoices/create_preview">create preview</a> endpoint.
   *
   * <p>By default, we prorate subscription changes. For example, if a customer signs up on May 1
   * for a 100 price, they’ll be billed 100 immediately. If on May 15 they switch to a 200 price,
   * then on June 1 they’ll be billed 250 (200 for a renewal of her subscription, plus a 50
   * prorating adjustment for half of the previous month’s 100 difference). Similarly, a downgrade
   * generates a credit that is applied to the next invoice. We also prorate when you make quantity
   * changes. You can also <a
   * href="https://stripe.com/billing/scripts/stripe-authored/proration">use scripts to prorate your
   * billing</a>. To learn more, see <a
   * href="https://stripe.com/billing/subscriptions/prorations">Prorations</a>.
   *
   * <p>Switching prices does not normally change the billing date or generate an immediate charge
   * unless:
   *
   * <p>
   *
   * <ul>
   *   <li>The billing interval is changed (for example, from monthly to yearly).
   *   <li>The subscription moves from free to paid.
   *   <li>A trial starts or ends.
   * </ul>
   *
   * <p>In these cases, we apply a credit for the unused time on the previous price, immediately
   * charge the customer using the new price, and reset the billing date. Learn about how <a
   * href="https://stripe.com/docs/billing/subscriptions/upgrade-downgrade#immediate-payment">Stripe
   * immediately attempts payment for subscription changes</a>.
   *
   * <p>If you want to charge for an upgrade immediately, pass {@code proration_behavior} as {@code
   * always_invoice} to create prorations, automatically invoice the customer for those proration
   * adjustments, and attempt to collect payment. If you pass {@code create_prorations}, the
   * prorations are created but not automatically invoiced. If you want to bill the customer for the
   * prorations before the subscription’s renewal date, you need to manually <a
   * href="https://stripe.com/docs/api/invoices/create">invoice the customer</a>.
   *
   * <p>If you don’t want to prorate, set the {@code proration_behavior} option to {@code none}.
   * With this option, the customer is billed 100 on May 1 and 200 on June 1. Similarly, if you set
   * {@code proration_behavior} to {@code none} when switching between different billing intervals
   * (for example, from monthly to yearly), we don’t generate any credits for the old subscription’s
   * unused time. We still reset the billing date and bill immediately for the new subscription.
   *
   * <p>Updating the quantity on a subscription many times in an hour may result in <a
   * href="https://stripe.com/docs/rate-limits">rate limiting</a>. If you need to bill for a
   * frequently changing quantity, consider integrating <a
   * href="https://stripe.com/docs/billing/subscriptions/usage-based">usage-based billing</a>
   * instead.
   */
  @Override
  public Subscription update(Map<String, Object> params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiRequest request =
        buildApiRequest(BaseAddress.API, ApiResource.RequestMethod.POST, path, params, options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * Updates an existing subscription to match the specified parameters. When changing prices or
   * quantities, we optionally prorate the price we charge next month to make up for any price
   * changes. To preview how the proration is calculated, use the <a
   * href="https://stripe.com/docs/api/invoices/create_preview">create preview</a> endpoint.
   *
   * <p>By default, we prorate subscription changes. For example, if a customer signs up on May 1
   * for a 100 price, they’ll be billed 100 immediately. If on May 15 they switch to a 200 price,
   * then on June 1 they’ll be billed 250 (200 for a renewal of her subscription, plus a 50
   * prorating adjustment for half of the previous month’s 100 difference). Similarly, a downgrade
   * generates a credit that is applied to the next invoice. We also prorate when you make quantity
   * changes. You can also <a
   * href="https://stripe.com/billing/scripts/stripe-authored/proration">use scripts to prorate your
   * billing</a>. To learn more, see <a
   * href="https://stripe.com/billing/subscriptions/prorations">Prorations</a>.
   *
   * <p>Switching prices does not normally change the billing date or generate an immediate charge
   * unless:
   *
   * <p>
   *
   * <ul>
   *   <li>The billing interval is changed (for example, from monthly to yearly).
   *   <li>The subscription moves from free to paid.
   *   <li>A trial starts or ends.
   * </ul>
   *
   * <p>In these cases, we apply a credit for the unused time on the previous price, immediately
   * charge the customer using the new price, and reset the billing date. Learn about how <a
   * href="https://stripe.com/docs/billing/subscriptions/upgrade-downgrade#immediate-payment">Stripe
   * immediately attempts payment for subscription changes</a>.
   *
   * <p>If you want to charge for an upgrade immediately, pass {@code proration_behavior} as {@code
   * always_invoice} to create prorations, automatically invoice the customer for those proration
   * adjustments, and attempt to collect payment. If you pass {@code create_prorations}, the
   * prorations are created but not automatically invoiced. If you want to bill the customer for the
   * prorations before the subscription’s renewal date, you need to manually <a
   * href="https://stripe.com/docs/api/invoices/create">invoice the customer</a>.
   *
   * <p>If you don’t want to prorate, set the {@code proration_behavior} option to {@code none}.
   * With this option, the customer is billed 100 on May 1 and 200 on June 1. Similarly, if you set
   * {@code proration_behavior} to {@code none} when switching between different billing intervals
   * (for example, from monthly to yearly), we don’t generate any credits for the old subscription’s
   * unused time. We still reset the billing date and bill immediately for the new subscription.
   *
   * <p>Updating the quantity on a subscription many times in an hour may result in <a
   * href="https://stripe.com/docs/rate-limits">rate limiting</a>. If you need to bill for a
   * frequently changing quantity, consider integrating <a
   * href="https://stripe.com/docs/billing/subscriptions/usage-based">usage-based billing</a>
   * instead.
   */
  public Subscription update(SubscriptionUpdateParams params) throws StripeException {
    return update(params, (RequestOptions) null);
  }

  /**
   * Updates an existing subscription to match the specified parameters. When changing prices or
   * quantities, we optionally prorate the price we charge next month to make up for any price
   * changes. To preview how the proration is calculated, use the <a
   * href="https://stripe.com/docs/api/invoices/create_preview">create preview</a> endpoint.
   *
   * <p>By default, we prorate subscription changes. For example, if a customer signs up on May 1
   * for a 100 price, they’ll be billed 100 immediately. If on May 15 they switch to a 200 price,
   * then on June 1 they’ll be billed 250 (200 for a renewal of her subscription, plus a 50
   * prorating adjustment for half of the previous month’s 100 difference). Similarly, a downgrade
   * generates a credit that is applied to the next invoice. We also prorate when you make quantity
   * changes. You can also <a
   * href="https://stripe.com/billing/scripts/stripe-authored/proration">use scripts to prorate your
   * billing</a>. To learn more, see <a
   * href="https://stripe.com/billing/subscriptions/prorations">Prorations</a>.
   *
   * <p>Switching prices does not normally change the billing date or generate an immediate charge
   * unless:
   *
   * <p>
   *
   * <ul>
   *   <li>The billing interval is changed (for example, from monthly to yearly).
   *   <li>The subscription moves from free to paid.
   *   <li>A trial starts or ends.
   * </ul>
   *
   * <p>In these cases, we apply a credit for the unused time on the previous price, immediately
   * charge the customer using the new price, and reset the billing date. Learn about how <a
   * href="https://stripe.com/docs/billing/subscriptions/upgrade-downgrade#immediate-payment">Stripe
   * immediately attempts payment for subscription changes</a>.
   *
   * <p>If you want to charge for an upgrade immediately, pass {@code proration_behavior} as {@code
   * always_invoice} to create prorations, automatically invoice the customer for those proration
   * adjustments, and attempt to collect payment. If you pass {@code create_prorations}, the
   * prorations are created but not automatically invoiced. If you want to bill the customer for the
   * prorations before the subscription’s renewal date, you need to manually <a
   * href="https://stripe.com/docs/api/invoices/create">invoice the customer</a>.
   *
   * <p>If you don’t want to prorate, set the {@code proration_behavior} option to {@code none}.
   * With this option, the customer is billed 100 on May 1 and 200 on June 1. Similarly, if you set
   * {@code proration_behavior} to {@code none} when switching between different billing intervals
   * (for example, from monthly to yearly), we don’t generate any credits for the old subscription’s
   * unused time. We still reset the billing date and bill immediately for the new subscription.
   *
   * <p>Updating the quantity on a subscription many times in an hour may result in <a
   * href="https://stripe.com/docs/rate-limits">rate limiting</a>. If you need to bill for a
   * frequently changing quantity, consider integrating <a
   * href="https://stripe.com/docs/billing/subscriptions/usage-based">usage-based billing</a>
   * instead.
   */
  public Subscription update(SubscriptionUpdateParams params, RequestOptions options)
      throws StripeException {
    String path = String.format("/v1/subscriptions/%s", ApiResource.urlEncodeId(this.getId()));
    ApiResource.checkNullTypedParams(path, params);
    ApiRequest request =
        buildApiRequest(
            BaseAddress.API,
            ApiResource.RequestMethod.POST,
            path,
            ApiRequestParams.paramsToMap(params),
            options);
    return getResponseGetter().request(request, Subscription.class);
  }

  /**
   * For more details about AutomaticTax, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class AutomaticTax extends StripeObject implements StripeActiveObject {
    /**
     * If Stripe disabled automatic tax, this enum describes why.
     *
     * <p>Equal to {@code requires_location_inputs}.
     */
    @SerializedName("disabled_reason")
    String disabledReason;

    /** Whether Stripe automatically computes tax on this subscription. */
    @SerializedName("enabled")
    Boolean enabled;

    /**
     * How {@code automatic_tax} was set ({@code explicit}, {@code managed_payments}, or {@code
     * tax_integration_configuration}) and why it may have been disabled.
     */
    @SerializedName("enablement_details")
    EnablementDetails enablementDetails;

    /**
     * The account that's liable for tax. If set, the business address and tax registrations
     * required to perform the tax calculation are loaded from this account. The tax transaction is
     * returned in the report of the connected account.
     */
    @SerializedName("liability")
    Liability liability;

    /**
     * For more details about EnablementDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EnablementDetails extends StripeObject {
      /**
       * Present when {@code source=tax_integration_configuration}, {@code
       * automatic_tax[enabled]=false}, and a conflicting parameter is recorded.
       */
      @SerializedName("integration_configuration_disabled_reason")
      IntegrationConfigurationDisabledReason integrationConfigurationDisabledReason;

      /**
       * How {@code automatic_tax} was set: {@code explicit}, {@code managed_payments}, or {@code
       * tax_integration_configuration}.
       *
       * <p>One of {@code explicit}, {@code managed_payments}, or {@code
       * tax_integration_configuration}.
       */
      @SerializedName("source")
      String source;

      /**
       * For more details about IntegrationConfigurationDisabledReason, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class IntegrationConfigurationDisabledReason extends StripeObject {
        /**
         * The parameter that prevented {@code automatic_tax} from being enabled (for example {@code
         * default_tax_rates}).
         */
        @SerializedName("conflicting_field")
        String conflictingField;
      }
    }

    /**
     * For more details about Liability, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Liability extends StripeObject implements StripeActiveObject {
      /** The connected account being referenced when {@code type} is {@code account}. */
      @SerializedName("account")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Account> account;

      /**
       * Type of the account referenced.
       *
       * <p>One of {@code account}, {@code application}, or {@code self}.
       */
      @SerializedName("type")
      String type;

      /** Get ID of expandable {@code account} object. */
      public String getAccount() {
        return (this.account != null) ? this.account.getId() : null;
      }

      public void setAccount(String id) {
        this.account = ApiResource.setExpandableFieldId(id, this.account);
      }

      /** Get expanded {@code account}. */
      public Account getAccountObject() {
        return (this.account != null) ? this.account.getExpanded() : null;
      }

      public void setAccountObject(Account expandableObject) {
        this.account = new ExpandableField<Account>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(account, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(liability, visitor);
    }
  }

  /**
   * For more details about BillingCycleAnchorConfig, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingCycleAnchorConfig extends StripeObject {
    /** The day of the month of the billing_cycle_anchor. */
    @SerializedName("day_of_month")
    Long dayOfMonth;

    /** The hour of the day of the billing_cycle_anchor. */
    @SerializedName("hour")
    Long hour;

    /** The minute of the hour of the billing_cycle_anchor. */
    @SerializedName("minute")
    Long minute;

    /** The month to start full cycle billing periods. */
    @SerializedName("month")
    Long month;

    /** The second of the minute of the billing_cycle_anchor. */
    @SerializedName("second")
    Long second;
  }

  /** The billing mode of the subscription. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingMode extends StripeObject {
    /** Configure behavior for flexible billing mode. */
    @SerializedName("flexible")
    Flexible flexible;

    /**
     * Controls how prorations and invoices for subscriptions are calculated and orchestrated.
     *
     * <p>One of {@code classic}, or {@code flexible}.
     */
    @SerializedName("type")
    String type;

    /** Details on when the current billing_mode was adopted. */
    @SerializedName("updated_at")
    Long updatedAt;

    /**
     * For more details about Flexible, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Flexible extends StripeObject {
      /**
       * Controls how invoices and invoice items display proration amounts and discount amounts.
       *
       * <p>One of {@code included}, or {@code itemized}.
       */
      @SerializedName("proration_discounts")
      String prorationDiscounts;
    }
  }

  /** Sets the billing schedule for the subscription. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingSchedule extends StripeObject implements StripeActiveObject {
    /** Specifies which subscription items the billing schedule applies to. */
    @SerializedName("applies_to")
    List<Subscription.BillingSchedule.AppliesTo> appliesTo;

    /** Specifies the end of billing period. */
    @SerializedName("bill_until")
    BillUntil billUntil;

    /** Unique identifier for the billing schedule. */
    @SerializedName("key")
    String key;

    /** Represents the entities that the billing schedule applies to. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class AppliesTo extends StripeObject implements StripeActiveObject {
      /** The billing schedule will apply to the subscription item with the given price ID. */
      @SerializedName("price")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Price> price;

      /**
       * Controls which subscription items the billing schedule applies to.
       *
       * <p>Equal to {@code price}.
       */
      @SerializedName("type")
      String type;

      /** Get ID of expandable {@code price} object. */
      public String getPrice() {
        return (this.price != null) ? this.price.getId() : null;
      }

      public void setPrice(String id) {
        this.price = ApiResource.setExpandableFieldId(id, this.price);
      }

      /** Get expanded {@code price}. */
      public Price getPriceObject() {
        return (this.price != null) ? this.price.getExpanded() : null;
      }

      public void setPriceObject(Price expandableObject) {
        this.price = new ExpandableField<Price>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(price, visitor);
      }
    }

    /** Specifies the end of billing period. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class BillUntil extends StripeObject {
      /** The timestamp the billing schedule will apply until. */
      @SerializedName("computed_timestamp")
      Long computedTimestamp;

      /** Specifies the billing period. */
      @SerializedName("duration")
      Duration duration;

      /** If specified, the billing schedule will apply until the specified timestamp. */
      @SerializedName("timestamp")
      Long timestamp;

      /**
       * Describes how the billing schedule will determine the end date. Either {@code duration} or
       * {@code timestamp}.
       *
       * <p>One of {@code duration}, or {@code timestamp}.
       */
      @SerializedName("type")
      String type;

      /**
       * Configures the {@code bill_until} date based on the provided {@code interval} and {@code
       * interval_count}.
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Duration extends StripeObject {
        /**
         * Specifies billing duration. Either {@code day}, {@code week}, {@code month} or {@code
         * year}.
         *
         * <p>One of {@code day}, {@code month}, {@code week}, or {@code year}.
         */
        @SerializedName("interval")
        String interval;

        /** The multiplier applied to the interval. */
        @SerializedName("interval_count")
        Long intervalCount;
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      if (appliesTo != null) {
        appliesTo.forEach(x -> visitActiveChild(x, visitor));
      }
    }
  }

  /**
   * For more details about BillingThresholds, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class BillingThresholds extends StripeObject {
    /** Monetary threshold that triggers the subscription to create an invoice. */
    @SerializedName("amount_gte")
    Long amountGte;

    /**
     * Indicates if the {@code billing_cycle_anchor} should be reset when a threshold is reached. If
     * true, {@code billing_cycle_anchor} will be updated to the date/time the threshold was last
     * reached; otherwise, the value will remain unchanged. This value may not be {@code true} if
     * the subscription contains items with plans that have {@code aggregate_usage=last_ever}.
     */
    @SerializedName("reset_billing_cycle_anchor")
    Boolean resetBillingCycleAnchor;
  }

  /**
   * For more details about CancellationDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CancellationDetails extends StripeObject implements StripeActiveObject {
    /**
     * Additional comments about why the user canceled the subscription, if the subscription was
     * canceled explicitly by the user.
     */
    @SerializedName("comment")
    String comment;

    /**
     * The customer submitted reason for why they canceled, if the subscription was canceled
     * explicitly by the user.
     *
     * <p>One of {@code customer_service}, {@code low_quality}, {@code missing_features}, {@code
     * other}, {@code switched_service}, {@code too_complex}, {@code too_expensive}, or {@code
     * unused}.
     */
    @SerializedName("feedback")
    String feedback;

    /**
     * Customized feedback options that provide deeper insight into why the subscription was
     * canceled, if the subscription was canceled explicitly by the user.
     */
    @SerializedName("feedback_option")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<FeedbackOption> feedbackOption;

    /**
     * Why this subscription was canceled.
     *
     * <p>One of {@code canceled_by_retention_policy}, {@code cancellation_requested}, {@code
     * payment_disputed}, or {@code payment_failed}.
     */
    @SerializedName("reason")
    String reason;

    /** Get ID of expandable {@code feedbackOption} object. */
    public String getFeedbackOption() {
      return (this.feedbackOption != null) ? this.feedbackOption.getId() : null;
    }

    public void setFeedbackOption(String id) {
      this.feedbackOption = ApiResource.setExpandableFieldId(id, this.feedbackOption);
    }

    /** Get expanded {@code feedbackOption}. */
    public FeedbackOption getFeedbackOptionObject() {
      return (this.feedbackOption != null) ? this.feedbackOption.getExpanded() : null;
    }

    public void setFeedbackOptionObject(FeedbackOption expandableObject) {
      this.feedbackOption =
          new ExpandableField<FeedbackOption>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(feedbackOption, visitor);
    }
  }

  /** Details about collection issues on the subscription. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class CollectionDetails extends StripeObject implements StripeActiveObject {
    /** Information about a collection issue requiring attention, if any. */
    @SerializedName("requires_attention")
    RequiresAttention requiresAttention;

    /** The collection issue that requires attention. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class RequiresAttention extends StripeObject implements StripeActiveObject {
      /** The invoice whose finalization failed and when it failed. */
      @SerializedName("failed_invoice_finalization")
      FailedInvoiceFinalization failedInvoiceFinalization;

      /**
       * Reason collection requires attention.
       *
       * <p>Equal to {@code failed_invoice_finalization}.
       */
      @SerializedName("reason")
      String reason;

      /** The invoice whose finalization failed and when it failed. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class FailedInvoiceFinalization extends StripeObject
          implements StripeActiveObject {
        /** Unix timestamp in seconds when the invoice failed finalization. */
        @SerializedName("failed_at")
        Long failedAt;

        /** ID of the invoice that failed finalization. */
        @SerializedName("invoice")
        @Getter(lombok.AccessLevel.NONE)
        @Setter(lombok.AccessLevel.NONE)
        ExpandableField<Invoice> invoice;

        /** Get ID of expandable {@code invoice} object. */
        public String getInvoice() {
          return (this.invoice != null) ? this.invoice.getId() : null;
        }

        public void setInvoice(String id) {
          this.invoice = ApiResource.setExpandableFieldId(id, this.invoice);
        }

        /** Get expanded {@code invoice}. */
        public Invoice getInvoiceObject() {
          return (this.invoice != null) ? this.invoice.getExpanded() : null;
        }

        public void setInvoiceObject(Invoice expandableObject) {
          this.invoice = new ExpandableField<Invoice>(expandableObject.getId(), expandableObject);
        }

        @Override
        public void forEachActiveChild(
            java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
          visitActiveChild(invoice, visitor);
        }
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(failedInvoiceFinalization, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(requiresAttention, visitor);
    }
  }

  /**
   * For more details about InvoiceSettings, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class InvoiceSettings extends StripeObject implements StripeActiveObject {
    /**
     * The account tax IDs associated with the subscription. Will be set on invoices generated by
     * the subscription.
     */
    @SerializedName("account_tax_ids")
    List<ExpandableField<TaxId>> accountTaxIds;

    /** A list of up to 4 custom fields to be displayed on the invoice. */
    @SerializedName("custom_fields")
    List<Subscription.InvoiceSettings.CustomField> customFields;

    /** An arbitrary string attached to the object. Often useful for displaying to users. */
    @SerializedName("description")
    String description;

    /** Footer to be displayed on the invoice. */
    @SerializedName("footer")
    String footer;

    @SerializedName("issuer")
    Issuer issuer;

    /** Get IDs of expandable {@code accountTaxIds} object list. */
    public List<String> getAccountTaxIds() {
      return (this.accountTaxIds != null)
          ? this.accountTaxIds.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setAccountTaxIds(List<String> ids) {
      if (ids == null) {
        this.accountTaxIds = null;
        return;
      }
      if (this.accountTaxIds != null
          && this.accountTaxIds.stream()
              .map(x -> x.getId())
              .collect(Collectors.toList())
              .equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.accountTaxIds =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<TaxId>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code accountTaxIds}. */
    public List<TaxId> getAccountTaxIdObjects() {
      return (this.accountTaxIds != null)
          ? this.accountTaxIds.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setAccountTaxIdObjects(List<TaxId> objs) {
      this.accountTaxIds =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<TaxId>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    /**
     * For more details about CustomField, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class CustomField extends StripeObject {
      /** The name of the custom field. */
      @SerializedName("name")
      String name;

      /** The value of the custom field. */
      @SerializedName("value")
      String value;
    }

    /**
     * For more details about Issuer, please refer to the <a href="https://docs.stripe.com/api">API
     * Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Issuer extends StripeObject implements StripeActiveObject {
      /** The connected account being referenced when {@code type} is {@code account}. */
      @SerializedName("account")
      @Getter(lombok.AccessLevel.NONE)
      @Setter(lombok.AccessLevel.NONE)
      ExpandableField<Account> account;

      /**
       * Type of the account referenced.
       *
       * <p>One of {@code account}, {@code application}, or {@code self}.
       */
      @SerializedName("type")
      String type;

      /** Get ID of expandable {@code account} object. */
      public String getAccount() {
        return (this.account != null) ? this.account.getId() : null;
      }

      public void setAccount(String id) {
        this.account = ApiResource.setExpandableFieldId(id, this.account);
      }

      /** Get expanded {@code account}. */
      public Account getAccountObject() {
        return (this.account != null) ? this.account.getExpanded() : null;
      }

      public void setAccountObject(Account expandableObject) {
        this.account = new ExpandableField<Account>(expandableObject.getId(), expandableObject);
      }

      @Override
      public void forEachActiveChild(
          java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
        visitActiveChild(account, visitor);
      }
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      if (accountTaxIds != null) {
        accountTaxIds.forEach(x -> visitActiveChild(x, visitor));
      }
      visitActiveChild(issuer, visitor);
    }
  }

  /**
   * For more details about LastPriceMigrationError, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class LastPriceMigrationError extends StripeObject {
    /** The time at which the price migration encountered an error. */
    @SerializedName("errored_at")
    Long erroredAt;

    /** The involved price pairs in each failed transition. */
    @SerializedName("failed_transitions")
    List<Subscription.LastPriceMigrationError.FailedTransition> failedTransitions;

    /**
     * The type of error encountered by the price migration.
     *
     * <p>Equal to {@code price_uniqueness_violation}.
     */
    @SerializedName("type")
    String type;

    /**
     * For more details about FailedTransition, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class FailedTransition extends StripeObject {
      /** The original price to be migrated. */
      @SerializedName("source_price")
      String sourcePrice;

      /** The intended resulting price of the migration. */
      @SerializedName("target_price")
      String targetPrice;
    }
  }

  /**
   * For more details about ManagedPayments, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ManagedPayments extends StripeObject {
    /**
     * Set to {@code true} to enable <a
     * href="https://docs.stripe.com/payments/managed-payments">Managed Payments</a>, Stripe's
     * merchant of record solution, for this session.
     */
    @SerializedName("enabled")
    Boolean enabled;
  }

  /**
   * The Pause Collection settings determine how we will pause collection for this subscription and
   * for how long the subscription should be paused.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PauseCollection extends StripeObject {
    /**
     * The payment collection behavior for this subscription while paused.
     *
     * <p>One of {@code keep_as_draft}, {@code mark_uncollectible}, or {@code void}.
     */
    @SerializedName("behavior")
    String behavior;

    /** The time after which the subscription will resume collecting payments. */
    @SerializedName("resumes_at")
    Long resumesAt;
  }

  /**
   * For more details about PaymentSettings, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PaymentSettings extends StripeObject {
    /** The ID of the mandate for the subscription's default payment method. */
    @SerializedName("mandate")
    String mandate;

    /** Payment-method-specific configuration to provide to invoices created by the subscription. */
    @SerializedName("payment_method_options")
    PaymentMethodOptions paymentMethodOptions;

    /**
     * The list of payment method types to provide to every invoice created by the subscription. If
     * not set, Stripe attempts to automatically determine the types to use by looking at the
     * invoice’s default payment method, the subscription’s default payment method, the customer’s
     * default payment method, and your <a
     * href="https://dashboard.stripe.com/settings/billing/invoice">invoice template settings</a>.
     */
    @SerializedName("payment_method_types")
    List<String> paymentMethodTypes;

    /**
     * Configure whether Stripe updates {@code subscription.default_payment_method} when payment
     * succeeds. Defaults to {@code off}.
     *
     * <p>One of {@code off}, or {@code on_subscription}.
     */
    @SerializedName("save_default_payment_method")
    String saveDefaultPaymentMethod;

    /**
     * For more details about PaymentMethodOptions, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PaymentMethodOptions extends StripeObject {
      /**
       * This sub-hash contains details about the Canadian pre-authorized debit payment method
       * options to pass to invoices created by the subscription.
       */
      @SerializedName("acss_debit")
      AcssDebit acssDebit;

      /**
       * This sub-hash contains details about the Bacs Direct Debit payment method options to pass
       * to invoices created by the subscription.
       */
      @SerializedName("bacs_debit")
      BacsDebit bacsDebit;

      /**
       * This sub-hash contains details about the Bancontact payment method options to pass to
       * invoices created by the subscription.
       */
      @SerializedName("bancontact")
      Bancontact bancontact;

      /**
       * This sub-hash contains details about the Billie payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("billie")
      Billie billie;

      /**
       * This sub-hash contains details about the Bizum payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("bizum")
      Bizum bizum;

      /**
       * This sub-hash contains details about the Blik payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("blik")
      Blik blik;

      /**
       * This sub-hash contains details about the Card payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("card")
      Card card;

      /**
       * This sub-hash contains details about the Check Scan payment method options to pass to
       * invoices created by the subscription.
       */
      @SerializedName("check_scan")
      CheckScan checkScan;

      /**
       * This sub-hash contains details about the Bank transfer payment method options to pass to
       * invoices created by the subscription.
       */
      @SerializedName("customer_balance")
      CustomerBalance customerBalance;

      /**
       * This sub-hash contains details about the Indonesia bank transfer payment method options to
       * pass to invoices created by the subscription.
       */
      @SerializedName("id_bank_transfer")
      IdBankTransfer idBankTransfer;

      /**
       * This sub-hash contains details about the Konbini payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("konbini")
      Konbini konbini;

      /**
       * This sub-hash contains details about the PayTo payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("payto")
      Payto payto;

      /**
       * This sub-hash contains details about the Pix payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("pix")
      Pix pix;

      /**
       * This sub-hash contains details about the SEPA Direct Debit payment method options to pass
       * to invoices created by the subscription.
       */
      @SerializedName("sepa_debit")
      SepaDebit sepaDebit;

      /**
       * This sub-hash contains details about the UPI payment method options to pass to invoices
       * created by the subscription.
       */
      @SerializedName("upi")
      Upi upi;

      /**
       * This sub-hash contains details about the ACH direct debit payment method options to pass to
       * invoices created by the subscription.
       */
      @SerializedName("us_bank_account")
      UsBankAccount usBankAccount;

      /**
       * This sub-hash contains details about the WeChat Pay payment method options to pass to
       * invoices created by the subscription.
       */
      @SerializedName("wechat_pay")
      WechatPay wechatPay;

      /**
       * For more details about AcssDebit, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class AcssDebit extends StripeObject {
        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * Bank account verification method. The default value is {@code automatic}.
         *
         * <p>One of {@code automatic}, {@code instant}, or {@code microdeposits}.
         */
        @SerializedName("verification_method")
        String verificationMethod;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /**
           * Transaction type of the mandate.
           *
           * <p>One of {@code business}, or {@code personal}.
           */
          @SerializedName("transaction_type")
          String transactionType;
        }
      }

      /**
       * For more details about BacsDebit, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class BacsDebit extends StripeObject {
        /** Controls when the funds will be captured from the customer's account. */
        @SerializedName("debit_behavior")
        String debitBehavior;

        @SerializedName("verification_method")
        String verificationMethod;
      }

      /**
       * For more details about Bancontact, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Bancontact extends StripeObject {
        /**
         * Preferred language of the Bancontact authorization page that the customer is redirected
         * to.
         *
         * <p>One of {@code de}, {@code en}, {@code fr}, or {@code nl}.
         */
        @SerializedName("preferred_language")
        String preferredLanguage;
      }

      /**
       * For more details about Billie, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Billie extends StripeObject {
        @SerializedName("company_details")
        CompanyDetails companyDetails;

        /**
         * For more details about CompanyDetails, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class CompanyDetails extends StripeObject {
          @SerializedName("registered_address")
          RegisteredAddress registeredAddress;

          /** Company or entity name. */
          @SerializedName("registered_name")
          String registeredName;

          /** The official registration number for the given registration type. */
          @SerializedName("registration_number")
          String registrationNumber;

          /**
           * Type of registration the company or entity holds in their registered country.
           *
           * <p>One of {@code ch_ein}, {@code de_hrb}, {@code dk_cvr}, {@code es_cif}, {@code
           * fi_tunnus}, {@code fr_siren}, {@code fr_siret}, {@code it_rea}, {@code nl_kvk}, {@code
           * no_org_number}, {@code no_pno}, {@code se_org_number}, {@code se_pno}, or {@code
           * uk_crn}.
           */
          @SerializedName("registration_type")
          String registrationType;

          /** VAT ID number. */
          @SerializedName("vat")
          String vat;

          /**
           * For more details about RegisteredAddress, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class RegisteredAddress extends StripeObject {
            /** City, district, suburb, town, or village. */
            @SerializedName("city")
            String city;

            /** Two-letter country code. */
            @SerializedName("country")
            String country;

            /** Address line 1 (for example, street, PO Box, or company name). */
            @SerializedName("line1")
            String line1;

            /** Address line 2 (for example, apartment, suite, unit, or building). */
            @SerializedName("line2")
            String line2;

            /** ZIP or postal code. */
            @SerializedName("postal_code")
            String postalCode;

            /** State, county, province, or region. */
            @SerializedName("state")
            String state;
          }
        }
      }

      /**
       * For more details about Bizum, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Bizum extends StripeObject {
        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /** Amount to be charged for future payments. Required when {@code amount_type=fixed}. */
          @SerializedName("amount")
          Long amount;

          /**
           * Indicates the mandate amount type.
           *
           * <p>Equal to {@code fixed}.
           */
          @SerializedName("amount_type")
          String amountType;
        }
      }

      /**
       * For more details about Blik, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Blik extends StripeObject {
        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /**
           * Date when the mandate expires and no further payments will be charged. If not provided,
           * the mandate will be set to be indefinite.
           */
          @SerializedName("expires_at")
          Long expiresAt;
        }
      }

      /**
       * For more details about Card, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Card extends StripeObject {
        /**
         * Controls early collection for eligible recurring payments on India-issued cards.
         * Target-date billing aims to debit on the billing-cycle date but does not guarantee that
         * date.
         */
        @SerializedName("debit_behavior")
        String debitBehavior;

        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * Selected network to process this Subscription on. Depends on the available networks of
         * the card attached to the Subscription. Can be only set confirm-time.
         */
        @SerializedName("network")
        String network;

        /**
         * We strongly recommend that you rely on our SCA Engine to automatically prompt your
         * customers for authentication based on risk level and <a
         * href="https://docs.stripe.com/strong-customer-authentication">other requirements</a>.
         * However, if you wish to request 3D Secure based on logic from your own fraud engine,
         * provide this option. Read our guide on <a
         * href="https://docs.stripe.com/payments/3d-secure/authentication-flow#manual-three-ds">manually
         * requesting 3D Secure</a> for more information on how this configuration interacts with
         * Radar and our SCA Engine.
         *
         * <p>One of {@code any}, {@code automatic}, or {@code challenge}.
         */
        @SerializedName("request_three_d_secure")
        String requestThreeDSecure;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /** Amount to be charged for future payments, specified in the presentment currency. */
          @SerializedName("amount")
          Long amount;

          /**
           * One of {@code fixed} or {@code maximum}. If {@code fixed}, the {@code amount} param
           * refers to the exact amount to be charged in future payments. If {@code maximum}, the
           * amount charged can be up to the value passed for the {@code amount} param.
           */
          @SerializedName("amount_type")
          String amountType;

          /**
           * A description of the mandate or subscription that is meant to be displayed to the
           * customer.
           */
          @SerializedName("description")
          String description;
        }
      }

      /**
       * For more details about CheckScan, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CheckScan extends StripeObject {}

      /**
       * For more details about CustomerBalance, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class CustomerBalance extends StripeObject {
        @SerializedName("bank_transfer")
        BankTransfer bankTransfer;

        /**
         * The funding method type to be used when there are not enough funds in the customer
         * balance. Permitted values include: {@code bank_transfer}.
         *
         * <p>Equal to {@code bank_transfer}.
         */
        @SerializedName("funding_type")
        String fundingType;

        /**
         * For more details about BankTransfer, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class BankTransfer extends StripeObject {
          @SerializedName("eu_bank_transfer")
          EuBankTransfer euBankTransfer;

          /**
           * The bank transfer type that can be used for funding. Permitted values include: {@code
           * eu_bank_transfer}, {@code gb_bank_transfer}, {@code jp_bank_transfer}, {@code
           * mx_bank_transfer}, or {@code us_bank_transfer}.
           */
          @SerializedName("type")
          String type;

          /**
           * For more details about EuBankTransfer, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class EuBankTransfer extends StripeObject {
            /**
             * The desired country code of the bank account information. Permitted values include:
             * {@code DE}, {@code FR}, {@code IE}, or {@code NL}.
             *
             * <p>One of {@code BE}, {@code DE}, {@code ES}, {@code FR}, {@code IE}, or {@code NL}.
             */
            @SerializedName("country")
            String country;
          }
        }
      }

      /**
       * For more details about IdBankTransfer, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class IdBankTransfer extends StripeObject {}

      /**
       * For more details about Konbini, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Konbini extends StripeObject {}

      /**
       * For more details about Payto, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Payto extends StripeObject {
        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /**
           * The maximum amount that can be collected in a single invoice. If you don't specify a
           * maximum, then there is no limit.
           */
          @SerializedName("amount")
          Long amount;

          /**
           * Only {@code maximum} is supported.
           *
           * <p>One of {@code fixed}, or {@code maximum}.
           */
          @SerializedName("amount_type")
          String amountType;

          /**
           * The purpose for which payments are made. Has a default value based on your merchant
           * category code.
           *
           * <p>One of {@code dependant_support}, {@code government}, {@code loan}, {@code
           * mortgage}, {@code other}, {@code pension}, {@code personal}, {@code retail}, {@code
           * salary}, {@code tax}, or {@code utility}.
           */
          @SerializedName("purpose")
          String purpose;
        }
      }

      /**
       * For more details about Pix, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Pix extends StripeObject {
        /** Timing configuration for collecting funds from the customer's account. */
        @SerializedName("debit_behavior")
        String debitBehavior;

        /**
         * The number of seconds after PaymentIntent confirmation when the Pix expires (between 60
         * and 1209600, inclusive). If unspecified, defaults to 14400 seconds (4 hours).
         */
        @SerializedName("expires_after_seconds")
        Long expiresAfterSeconds;

        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /** Amount to be charged for future payments. */
          @SerializedName("amount")
          Long amount;

          /**
           * Determines if the amount includes the IOF tax.
           *
           * <p>One of {@code always}, or {@code never}.
           */
          @SerializedName("amount_includes_iof")
          String amountIncludesIof;

          /**
           * Date when the mandate expires and no further payments will be charged, in {@code
           * YYYY-MM-DD}.
           */
          @SerializedName("end_date")
          String endDate;

          /**
           * Schedule at which the future payments will be charged.
           *
           * <p>One of {@code halfyearly}, {@code monthly}, {@code quarterly}, {@code weekly}, or
           * {@code yearly}.
           */
          @SerializedName("payment_schedule")
          String paymentSchedule;
        }
      }

      /**
       * For more details about SepaDebit, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class SepaDebit extends StripeObject {
        /** Controls when the funds will be captured from the customer's account. */
        @SerializedName("debit_behavior")
        String debitBehavior;
      }

      /**
       * For more details about Upi, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Upi extends StripeObject {
        /**
         * Controls when the funds will be captured from the customer's account. Defaults to {@code
         * not_specified}. Omitting this parameter on an update preserves the saved value; passing
         * {@code not_specified} clears it. Early collection is best effort and doesn't guarantee an
         * exact debit date.
         */
        @SerializedName("debit_behavior")
        String debitBehavior;

        @SerializedName("mandate_options")
        MandateOptions mandateOptions;

        /**
         * For more details about MandateOptions, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class MandateOptions extends StripeObject {
          /** Amount to be charged for future payments. */
          @SerializedName("amount")
          Long amount;

          /**
           * One of {@code fixed} or {@code maximum}. If {@code fixed}, the {@code amount} param
           * refers to the exact amount to be charged in future payments. If {@code maximum}, the
           * amount charged can be up to the value passed for the {@code amount} param.
           */
          @SerializedName("amount_type")
          String amountType;

          /**
           * A description of the mandate or subscription that is meant to be displayed to the
           * customer.
           */
          @SerializedName("description")
          String description;

          /** End date of the mandate or subscription. */
          @SerializedName("end_date")
          Long endDate;
        }
      }

      /**
       * For more details about UsBankAccount, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class UsBankAccount extends StripeObject {
        @SerializedName("financial_connections")
        FinancialConnections financialConnections;

        /**
         * Bank account verification method. The default value is {@code automatic}.
         *
         * <p>One of {@code automatic}, {@code instant}, or {@code microdeposits}.
         */
        @SerializedName("verification_method")
        String verificationMethod;

        /**
         * For more details about FinancialConnections, please refer to the <a
         * href="https://docs.stripe.com/api">API Reference.</a>
         */
        @Getter
        @Setter
        @EqualsAndHashCode(callSuper = false)
        public static class FinancialConnections extends StripeObject {
          @SerializedName("filters")
          Filters filters;

          /**
           * The list of permissions to request. The {@code payment_method} permission must be
           * included.
           */
          @SerializedName("permissions")
          List<String> permissions;

          /** Data features requested to be retrieved upon account creation. */
          @SerializedName("prefetch")
          List<String> prefetch;

          /**
           * For more details about Filters, please refer to the <a
           * href="https://docs.stripe.com/api">API Reference.</a>
           */
          @Getter
          @Setter
          @EqualsAndHashCode(callSuper = false)
          public static class Filters extends StripeObject {
            /**
             * The account subcategories to use to filter for possible accounts to link. Valid
             * subcategories are {@code checking} and {@code savings}.
             */
            @SerializedName("account_subcategories")
            List<String> accountSubcategories;

            /** The institution to use to filter for possible accounts to link. */
            @SerializedName("institution")
            String institution;
          }
        }
      }

      /**
       * For more details about WechatPay, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class WechatPay extends StripeObject {
        /**
         * The app ID registered with WeChat Pay. Only required when client is {@code ios} or {@code
         * android}.
         */
        @SerializedName("app_id")
        String appId;

        /**
         * The client type that the end customer will pay from.
         *
         * <p>One of {@code android}, {@code ios}, {@code mobile_web}, or {@code web}.
         */
        @SerializedName("client")
        String client;
      }
    }
  }

  /**
   * For more details about PendingInvoiceItemInterval, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PendingInvoiceItemInterval extends StripeObject {
    /**
     * Specifies invoicing frequency. Either {@code day}, {@code week}, {@code month} or {@code
     * year}.
     *
     * <p>One of {@code day}, {@code month}, {@code week}, or {@code year}.
     */
    @SerializedName("interval")
    String interval;

    /**
     * The number of intervals between invoices. For example, {@code interval=month} and {@code
     * interval_count=3} bills every 3 months. Maximum of one year interval allowed (1 year, 12
     * months, or 52 weeks).
     */
    @SerializedName("interval_count")
    Long intervalCount;
  }

  /**
   * Pending Updates store the changes pending from a previous update that will be applied to the
   * Subscription upon successful payment.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PendingUpdate extends StripeObject implements StripeActiveObject {
    /**
     * If the update is applied, determines the date of the first full invoice, and, for plans with
     * {@code month} or {@code year} intervals, the day of the month for subsequent invoices. The
     * timestamp is in UTC format.
     */
    @SerializedName("billing_cycle_anchor")
    Long billingCycleAnchor;

    /**
     * Indicates whether this subscription should cancel at the end of the current period if the
     * update is applied.
     */
    @SerializedName("cancel_at_period_end")
    Boolean cancelAtPeriodEnd;

    /**
     * The pending subscription-level discount that will be applied when the pending update is
     * applied.
     */
    @SerializedName("discount")
    Discount discount;

    /**
     * The discounts that will be applied to the subscription when the pending update is applied.
     * Use {@code expand[]=discounts} to expand each discount.
     */
    @SerializedName("discounts")
    List<ExpandableField<Discount>> discounts;

    /**
     * The point after which the changes reflected by this update will be discarded and no longer
     * applied.
     */
    @SerializedName("expires_at")
    Long expiresAt;

    /**
     * Set of <a href="https://docs.stripe.com/api/metadata">key-value pairs</a> that you can attach
     * to an object. This can be useful for storing additional information about the object in a
     * structured format.
     */
    @SerializedName("metadata")
    Map<String, String> metadata;

    /** The number of iterations of prebilling to apply. */
    @SerializedName("prebilling_iterations")
    Long prebillingIterations;

    @SerializedName("presentment_details")
    PresentmentDetails presentmentDetails;

    /**
     * List of subscription items, each with an attached plan, that will be set if the update is
     * applied.
     */
    @SerializedName("subscription_items")
    List<SubscriptionItem> subscriptionItems;

    /**
     * Unix timestamp representing the end of the trial period the customer will get before being
     * charged for the first time, if the update is applied.
     */
    @SerializedName("trial_end")
    Long trialEnd;

    /**
     * Indicates whether the subscription inherits a plan's {@code trial_period_days} or the trial
     * period of a price specified in {@code items[].price}. Setting {@code trial_end} per
     * subscription is preferred, and this defaults to {@code false}. Setting this flag to {@code
     * true} together with {@code trial_end} is not allowed. See <a
     * href="https://docs.stripe.com/billing/subscriptions/trials/free-trials">Using trial periods
     * on subscriptions</a> to learn more.
     */
    @SerializedName("trial_from_plan")
    Boolean trialFromPlan;

    /** Get IDs of expandable {@code discounts} object list. */
    public List<String> getDiscounts() {
      return (this.discounts != null)
          ? this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList())
          : null;
    }

    public void setDiscounts(List<String> ids) {
      if (ids == null) {
        this.discounts = null;
        return;
      }
      if (this.discounts != null
          && this.discounts.stream().map(x -> x.getId()).collect(Collectors.toList()).equals(ids)) {
        // noop if the ids are equal to what are already present
        return;
      }
      this.discounts =
          (ids != null)
              ? ids.stream()
                  .map(id -> new ExpandableField<Discount>(id, null))
                  .collect(Collectors.toList())
              : null;
    }

    /** Get expanded {@code discounts}. */
    public List<Discount> getDiscountObjects() {
      return (this.discounts != null)
          ? this.discounts.stream().map(x -> x.getExpanded()).collect(Collectors.toList())
          : null;
    }

    public void setDiscountObjects(List<Discount> objs) {
      this.discounts =
          objs != null
              ? objs.stream()
                  .map(x -> new ExpandableField<Discount>(x.getId(), x))
                  .collect(Collectors.toList())
              : null;
    }

    /**
     * For more details about PresentmentDetails, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class PresentmentDetails extends StripeObject {
      /** Currency used for customer payments. */
      @SerializedName("presentment_currency")
      String presentmentCurrency;
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(discount, visitor);
      if (discounts != null) {
        discounts.forEach(x -> visitActiveChild(x, visitor));
      }
      if (subscriptionItems != null) {
        subscriptionItems.forEach(x -> visitActiveChild(x, visitor));
      }
    }
  }

  /** Prebilling stores the time period and invoice for a Subscription billed in advance. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Prebilling extends StripeObject implements StripeActiveObject {
    /** ID of the prebilling invoice. */
    @SerializedName("invoice")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Invoice> invoice;

    /** The end of the last period for which the invoice pre-bills. */
    @SerializedName("period_end")
    Long periodEnd;

    /** The start of the first period for which the invoice pre-bills. */
    @SerializedName("period_start")
    Long periodStart;

    /**
     * Whether to cancel or preserve {@code prebilling} if the subscription is updated during the
     * prebilled period.
     *
     * <p>One of {@code prebill}, or {@code reset}.
     */
    @SerializedName("update_behavior")
    String updateBehavior;

    /** Get ID of expandable {@code invoice} object. */
    public String getInvoice() {
      return (this.invoice != null) ? this.invoice.getId() : null;
    }

    public void setInvoice(String id) {
      this.invoice = ApiResource.setExpandableFieldId(id, this.invoice);
    }

    /** Get expanded {@code invoice}. */
    public Invoice getInvoiceObject() {
      return (this.invoice != null) ? this.invoice.getExpanded() : null;
    }

    public void setInvoiceObject(Invoice expandableObject) {
      this.invoice = new ExpandableField<Invoice>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(invoice, visitor);
    }
  }

  /**
   * For more details about PresentmentDetails, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class PresentmentDetails extends StripeObject {
    /** Currency used for customer payments. */
    @SerializedName("presentment_currency")
    String presentmentCurrency;
  }

  /** Describes changes to the subscription's status. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusDetails extends StripeObject {
    /** Indicates when and why the subscription transitioned to the paused status. */
    @SerializedName("paused")
    Paused paused;

    /** Indicates when and why the subscription transitioned to the paused status. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Paused extends StripeObject {
      /** Information on the {@code type=subscription} pause. */
      @SerializedName("subscription")
      InnerSubscription subscription;

      /**
       * Unix timestamp in seconds of when the subscription status transitioned to {@code paused}.
       */
      @SerializedName("transitioned_at")
      Long transitionedAt;

      /**
       * The type of pause.
       *
       * <p>Equal to {@code subscription}.
       */
      @SerializedName("type")
      String type;

      /** Information on the {@code type=subscription} pause. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class InnerSubscription extends StripeObject {
        /**
         * The reason that the subscription was paused.
         *
         * <p>One of {@code final_payment_failure}, {@code first_payment_failure}, {@code
         * pause_requested}, {@code system}, or {@code trial_end_without_payment_method}.
         */
        @SerializedName("type")
        String type;
      }
    }
  }

  /**
   * For more details about TransferData, please refer to the <a
   * href="https://docs.stripe.com/api">API Reference.</a>
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TransferData extends StripeObject implements StripeActiveObject {
    /**
     * A non-negative decimal between 0 and 100, with at most two decimal places. This represents
     * the percentage of the subscription invoice total that will be transferred to the destination
     * account. By default, the entire amount is transferred to the destination.
     */
    @SerializedName("amount_percent")
    BigDecimal amountPercent;

    /** The account where funds from the payment will be transferred to upon payment success. */
    @SerializedName("destination")
    @Getter(lombok.AccessLevel.NONE)
    @Setter(lombok.AccessLevel.NONE)
    ExpandableField<Account> destination;

    /** Get ID of expandable {@code destination} object. */
    public String getDestination() {
      return (this.destination != null) ? this.destination.getId() : null;
    }

    public void setDestination(String id) {
      this.destination = ApiResource.setExpandableFieldId(id, this.destination);
    }

    /** Get expanded {@code destination}. */
    public Account getDestinationObject() {
      return (this.destination != null) ? this.destination.getExpanded() : null;
    }

    public void setDestinationObject(Account expandableObject) {
      this.destination = new ExpandableField<Account>(expandableObject.getId(), expandableObject);
    }

    @Override
    public void forEachActiveChild(
        java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
      visitActiveChild(destination, visitor);
    }
  }

  /** Configures how this subscription behaves during the trial period. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class TrialSettings extends StripeObject {
    /** Defines how a subscription behaves when a trial ends. */
    @SerializedName("end_behavior")
    EndBehavior endBehavior;

    /** Defines how a subscription behaves when a trial ends. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class EndBehavior extends StripeObject {
      /**
       * Indicates how the subscription's billing cycle anchor is reset when a trial ends. If not
       * set, the default is {@code now}.
       *
       * <p>One of {@code now}, or {@code unchanged}.
       */
      @SerializedName("billing_cycle_anchor")
      String billingCycleAnchor;

      /**
       * Indicates how the subscription should change when the trial ends if the user did not
       * provide a payment method.
       *
       * <p>One of {@code cancel}, {@code create_invoice}, or {@code pause}.
       */
      @SerializedName("missing_payment_method")
      String missingPaymentMethod;
    }
  }

  @Override
  public void forEachActiveChild(
      java.util.function.Consumer<com.stripe.model.StripeActiveObject> visitor) {
    visitActiveChild(application, visitor);
    visitActiveChild(automaticTax, visitor);
    if (billingSchedules != null) {
      billingSchedules.forEach(x -> visitActiveChild(x, visitor));
    }
    visitActiveChild(cancellationDetails, visitor);
    visitActiveChild(collectionDetails, visitor);
    visitActiveChild(customer, visitor);
    visitActiveChild(defaultPaymentMethod, visitor);
    visitActiveChild(defaultSource, visitor);
    if (defaultTaxRates != null) {
      defaultTaxRates.forEach(x -> visitActiveChild(x, visitor));
    }
    if (discounts != null) {
      discounts.forEach(x -> visitActiveChild(x, visitor));
    }
    visitActiveChild(invoiceSettings, visitor);
    visitActiveChild(items, visitor);
    visitActiveChild(latestInvoice, visitor);
    visitActiveChild(onBehalfOf, visitor);
    visitActiveChild(pendingSetupIntent, visitor);
    visitActiveChild(pendingUpdate, visitor);
    visitActiveChild(prebilling, visitor);
    visitActiveChild(schedule, visitor);
    visitActiveChild(testClock, visitor);
    visitActiveChild(transferData, visitor);
  }
}
