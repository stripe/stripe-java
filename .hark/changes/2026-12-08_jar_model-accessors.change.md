---
title: Keep SDK request state out of Java model serialization.
semver_level: major
---

- Removes lombok getters for `requestOptions` and `requestParams` and replaces them with `paginationRequestOptions` and `paginationRequestParams` on v1 collections.
- Removes `rawJson()` from `EphemeralKey`.
- Removes `getResponseGetters` from v1 Event objects.


