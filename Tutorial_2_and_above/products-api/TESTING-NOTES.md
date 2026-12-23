# Testing Notes

- **What I tested and why:** `ProductServiceTest` covers every public method of `ProductService`, including the not-found path of `getProductById` and `deleteProduct`, `InMemoryProductRepositoryTest` covers assigning ids, missing ids and deleting, and `DigitalProductTest` covers the price rule and both edges of the 0 to 20% discount rule, where the tests showed that `setPrice` accepted -0.01, `applyDiscount` accepted -0.01 and 0.21, and a new product started with a discounted price of 0.0 instead of its own price.

- **Why the repository is mocked:** `ProductServiceTest` gives `ProductService` a Mockito mock of `ProductRepository`, so when one of its tests fails the problem is in `ProductService` or the products it uses and not in how `InMemoryProductRepository` stores data.

- **What coverage showed:** Line coverage of `ProductService` went from 58% to 100% after I added tests for `findByName` and `getAllSummaries`, but the 20% cap in `PhysicalProduct.applyDiscount`, `InMemoryProductRepository.findAll`, the endpoints in `ProductController` and the 404 response from `GlobalExceptionHandler` are still not tested.
