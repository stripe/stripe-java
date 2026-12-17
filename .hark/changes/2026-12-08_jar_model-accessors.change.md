---
title: Keep SDK request state out of Java model serialization.
semver_level: major
released_in_version: 35.0.0
---

- Removes lombok getters for `requestOptions` and `requestParams` and replaces them with `paginationRequestOptions` and `paginationRequestParams` on v1 collections.
- Removes `getRawJson()` from `EphemeralKey` and replaces it with `rawJson()`.
- Removes `getResponseGetter` from v1 Event objects.
- Removes `getResponseOptions` and `getResponseParams` public methods from v2 collections.
