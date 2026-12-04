---
title: Use the originating request credential, account, and context for instance methods
semver_level: major
---

A call such as `customer.delete()` now reuses the credential, Stripe account, and Stripe context from the request that returned the customer. Options passed to an instance method override those values. To use a different client configuration, call the service method on that client.
