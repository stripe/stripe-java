---
title: Use the originating request credential, account, and context for instance methods
semver_level: major
released_in_version: 35.0.0
---

A call such as `customer.delete()` now reuses the credential, Stripe account, and Stripe context from the request that returned the customer. Options passed to an instance method override those values.
