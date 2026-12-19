// File generated from our OpenAPI spec
package com.stripe.model.v2.data;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.stripe.model.HasId;
import com.stripe.model.StringInt64TypeAdapter;
import com.stripe.model.StripeObject;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * The {@code QueryRun} resource represents an execution of ad-hoc SQL. Once created, Stripe
 * processes the query. When the query has finished running, the object provides a reference to the
 * results. A {@code QueryRun} and its results are retained for 90 days after the run completes.
 * After that, Stripe deletes them and retrieving the {@code QueryRun} returns a {@code 404} error.
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class QueryRun extends StripeObject implements HasId {
  /** Time at which the {@code QueryRun} was created. */
  @SerializedName("created")
  Instant created;

  /**
   * Execution duration, rounded to the nearest second, including engine queuing and result
   * streaming. Excludes time queued before submission to the query engine and subsequent
   * result-file preparation. Null while running or when execution timing is unavailable.
   */
  @SerializedName("execution_seconds")
  Long executionSeconds;

  /**
   * The file format of the result. Only applicable when the result is a file.
   *
   * <p>Equal to {@code csv}.
   */
  @SerializedName("format")
  String format;

  /** The unique identifier of the {@code QueryRun}. */
  @Getter(onMethod_ = {@Override})
  @SerializedName("id")
  String id;

  /** Whether the {@code QueryRun} was executed in live mode. */
  @SerializedName("livemode")
  Boolean livemode;

  /**
   * String representing the object's type. Objects of the same type share the same value of the
   * object field.
   *
   * <p>Equal to {@code v2.data.query_run}.
   */
  @SerializedName("object")
  String object;

  /** The query that was submitted for execution. */
  @SerializedName("query")
  Query query;

  /** Time at which the data used by this query was last refreshed. */
  @SerializedName("refreshed_at")
  Instant refreshedAt;

  /** The result of the {@code QueryRun}, populated when it has completed. */
  @SerializedName("result")
  Result result;

  /** Settings applied to the generated result file. */
  @SerializedName("result_options")
  ResultOptions resultOptions;

  /**
   * The current status of the {@code QueryRun}.
   *
   * <p>One of {@code canceled}, {@code failed}, {@code running}, or {@code succeeded}.
   */
  @SerializedName("status")
  String status;

  /** Additional details about the current state of the {@code QueryRun}. */
  @SerializedName("status_details")
  StatusDetails statusDetails;

  /** Timestamps of when the {@code QueryRun} entered each terminal status. */
  @SerializedName("status_transitions")
  StatusTransitions statusTransitions;

  /**
   * The usage the {@code QueryRun} consumed, for example {@code {"units": "2"}}. Populated only
   * when you request {@code usage} with {@code include} on retrieve or list. Null when you omit the
   * include, always null on create, and null while the run is queued or running. Also null,
   * permanently, when usage is unavailable for the run, such as a run that finished before usage
   * charging was active for your account. Units are independent of credits, trials, and rates.
   */
  @SerializedName("usage")
  Usage usage;

  /** The query that was submitted for execution. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Query extends StripeObject {
    /** Ad-hoc SQL to execute. The maximum length is 100,000 characters. */
    @SerializedName("sql")
    String sql;
  }

  /** The result of the {@code QueryRun}, populated when it has completed. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Result extends StripeObject {
    /** The total number of columns in the result. */
    @SerializedName("col_count")
    @JsonAdapter(StringInt64TypeAdapter.class)
    Long colCount;

    /** File result with a download URL. This is the default result type. */
    @SerializedName("file")
    File file;

    /**
     * Inline result with data returned directly. Only present when requested via {@code
     * include[0]=result.inline}.
     */
    @SerializedName("inline")
    Inline inline;

    /** The total number of data rows in the result, excluding any header row. */
    @SerializedName("row_count")
    @JsonAdapter(StringInt64TypeAdapter.class)
    Long rowCount;

    /** File result with a download URL. This is the default result type. */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class File extends StripeObject {
      /** The schema of the result data. */
      @SerializedName("columns")
      List<QueryRun.Result.File.Column> columns;

      /**
       * The content type of the file.
       *
       * <p>Equal to {@code csv}.
       */
      @SerializedName("content_type")
      String contentType;

      /** A pre-signed URL that allows secure, time-limited access to download the file. */
      @SerializedName("download_url")
      DownloadUrl downloadUrl;

      /** The total size of the file in bytes. */
      @SerializedName("size")
      @JsonAdapter(StringInt64TypeAdapter.class)
      Long size;

      /**
       * For more details about Column, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Column extends StripeObject {
        /** The name of the column. */
        @SerializedName("name")
        String name;

        /**
         * The data type of the column.
         *
         * <p>One of {@code bigint}, {@code boolean}, {@code date}, {@code datetime}, {@code
         * decimal}, {@code double}, {@code integer}, {@code timestamp}, or {@code varchar}.
         */
        @SerializedName("type")
        String type;
      }

      /** A pre-signed URL that allows secure, time-limited access to download the file. */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class DownloadUrl extends StripeObject {
        /** The time that the URL expires. */
        @SerializedName("expires_at")
        Instant expiresAt;

        /** The URL that can be used for accessing the file. */
        @SerializedName("url")
        String url;
      }
    }

    /**
     * Inline result with data returned directly. Only present when requested via {@code
     * include[0]=result.inline}.
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class Inline extends StripeObject {
      /** The schema of the result data. */
      @SerializedName("columns")
      List<QueryRun.Result.Inline.Column> columns;

      /** Token for the next page of rows. */
      @SerializedName("next_page_url")
      String nextPageUrl;

      /** Token for the previous page of rows. */
      @SerializedName("previous_page_url")
      String previousPageUrl;

      /** The result rows, each represented as a map of column name to value. */
      @SerializedName("rows")
      List<QueryRun.Result.Inline.Row> rows;

      /**
       * For more details about Column, please refer to the <a
       * href="https://docs.stripe.com/api">API Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Column extends StripeObject {
        /** The name of the column. */
        @SerializedName("name")
        String name;

        /**
         * The data type of the column.
         *
         * <p>One of {@code bigint}, {@code boolean}, {@code date}, {@code datetime}, {@code
         * decimal}, {@code double}, {@code integer}, {@code timestamp}, or {@code varchar}.
         */
        @SerializedName("type")
        String type;
      }

      /**
       * For more details about Row, please refer to the <a href="https://docs.stripe.com/api">API
       * Reference.</a>
       */
      @Getter
      @Setter
      @EqualsAndHashCode(callSuper = false)
      public static class Row extends StripeObject {
        /** The column data in this row, keyed by column name. */
        @SerializedName("data")
        Map<String, Object> data;
      }
    }
  }

  /** Settings applied to the generated result file. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class ResultOptions extends StripeObject {
    /**
     * The compression applied to the generated result file. Defaults to {@code none}. This applies
     * only to downloadable file results.
     *
     * <p>One of {@code none}, or {@code zip}.
     */
    @SerializedName("compression")
    String compression;
  }

  /** Additional details about the current state of the {@code QueryRun}. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusDetails extends StripeObject {
    /**
     * Time at which the run was canceled. Populated when the run is in the {@code canceled} state.
     */
    @SerializedName("canceled_at")
    Instant canceledAt;

    /**
     * Error code categorizing the reason the run failed.
     *
     * <p>One of {@code execution_failed}, {@code file_size_above_limit}, {@code internal_error},
     * {@code query_run_invalid_sql}, or {@code resource_limit_exceeded}.
     */
    @SerializedName("code")
    String code;

    /** Error message with additional details about the failure. */
    @SerializedName("message")
    String message;

    /** Errors found in the submitted SQL. Populated when the failure was caused by invalid SQL. */
    @SerializedName("query_errors")
    List<QueryRun.StatusDetails.QueryError> queryErrors;

    /**
     * For more details about QueryError, please refer to the <a
     * href="https://docs.stripe.com/api">API Reference.</a>
     */
    @Getter
    @Setter
    @EqualsAndHashCode(callSuper = false)
    public static class QueryError extends StripeObject {
      /** A human-readable description of the error. */
      @SerializedName("message")
      String message;

      /** A short identifier categorizing the type of error. */
      @SerializedName("type")
      String type;
    }
  }

  /** Timestamps of when the {@code QueryRun} entered each terminal status. */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class StatusTransitions extends StripeObject {
    /** Time at which the run was canceled. */
    @SerializedName("canceled_at")
    Instant canceledAt;

    /** Time at which the run failed. */
    @SerializedName("failed_at")
    Instant failedAt;

    /** Time at which the run succeeded. */
    @SerializedName("succeeded_at")
    Instant succeededAt;
  }

  /**
   * The usage the {@code QueryRun} consumed, for example {@code {"units": "2"}}. Populated only
   * when you request {@code usage} with {@code include} on retrieve or list. Null when you omit the
   * include, always null on create, and null while the run is queued or running. Also null,
   * permanently, when usage is unavailable for the run, such as a run that finished before usage
   * charging was active for your account. Units are independent of credits, trials, and rates.
   */
  @Getter
  @Setter
  @EqualsAndHashCode(callSuper = false)
  public static class Usage extends StripeObject {
    /**
     * The number of usage units the run consumed. This is a non-negative integer. It is 0 for a run
     * that failed or was canceled, and for a run that did no billable work, such as one served from
     * the query engine's cache or one that returned no rows. It is independent of credits, trials,
     * and rates.
     */
    @SerializedName("units")
    @JsonAdapter(StringInt64TypeAdapter.class)
    Long units;
  }
}
