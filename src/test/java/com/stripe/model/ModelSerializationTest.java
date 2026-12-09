package com.stripe.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.google.gson.JsonParser;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class ModelSerializationTest {
  private final ObjectMapper mapper = new ObjectMapper();

  @Test
  void paginationStateIsNotExposedAsJsonProperties() {
    String[] internalProperties = {
      "responseGetter", "requestOptions", "requestParams", "pageTypeToken"
    };
    assertProperties(StripeCollection.class, "hasMore", internalProperties);
    assertProperties(StripeSearchResult.class, "nextPage", internalProperties);
    assertProperties(com.stripe.model.v2.StripeCollection.class, "nextPageUrl", internalProperties);
    assertProperties(
        com.stripe.model.v2.StripeSearchResult.class, "totalCount", internalProperties);
  }

  @Test
  void v1PaginationParamsStayOutOfSerializedPages() {
    StripeCollection<Invoice> collection = new StripeCollection<>();
    collection.setObject("list");
    collection.setRequestParams(Collections.singletonMap("limit", 2));

    StripeSearchResult<Invoice> searchResult = new StripeSearchResult<>();
    searchResult.setObject("search_result");
    searchResult.setRequestParams(Collections.singletonMap("query", "example"));

    assertPageJson(collection, "list");
    assertPageJson(searchResult, "search_result");
  }

  @Test
  void eventRequestStateIsNotExposedAsJsonProperties() throws NoSuchFieldException {
    assertProperties(Event.Data.class, "previousAttributes", "responseGetter");
    assertProperties(
        com.stripe.model.v2.core.Event.class, "id", "responseGetter", "relatedObjectAuthenticator");
    assertProperties(com.stripe.model.v2.core.EventNotification.class, "id", "client");
    assertProperties(Invoice.class, "id", "responseGetter");

    assertTrue(
        Modifier.isTransient(Event.Data.class.getDeclaredField("responseGetter").getModifiers()));
    assertTrue(
        Modifier.isTransient(
            com.stripe.model.v2.core.Event.class
                .getDeclaredField("responseGetter")
                .getModifiers()));
  }

  @Test
  void ephemeralKeyPreservesWireFieldsAndExplicitRawJsonAccess() {
    EphemeralKey key = new EphemeralKey();
    key.setSecret("example");
    key.setRawJson("{\"secret\":\"example\"}");

    JsonNode json = mapper.valueToTree(key);
    assertEquals("example", json.path("secret").asText());
    assertFalse(json.has("rawJson"));
    assertEquals("{\"secret\":\"example\"}", key.rawJson());
  }

  private void assertPageJson(StripeObject page, String objectType) {
    JsonNode jackson = mapper.valueToTree(page);
    assertEquals(objectType, jackson.path("object").asText());
    assertFalse(jackson.has("requestParams"));
    com.google.gson.JsonObject gson = JsonParser.parseString(page.toJson()).getAsJsonObject();
    assertEquals(objectType, gson.get("object").getAsString());
    assertFalse(gson.has("request_params"));
  }

  private void assertProperties(Class<?> type, String wireField, String... internalFields) {
    Set<String> properties =
        mapper.getSerializationConfig().introspect(mapper.constructType(type)).findProperties()
            .stream()
            .filter(BeanPropertyDefinition::couldSerialize)
            .map(BeanPropertyDefinition::getName)
            .collect(Collectors.toSet());

    assertTrue(properties.contains(wireField), type.getName() + "." + wireField);
    for (String field : internalFields) {
      assertFalse(properties.contains(field), type.getName() + "." + field);
    }
  }
}
