---
title: Keep SDK request state out of Java model serialization.
semver_level: major
---

Use `paginationRequestOptions()` and `paginationRequestParams()` on v1 collection types, and `rawJson()` on `EphemeralKey`. Automatic pagination and event fetching still work as before.
