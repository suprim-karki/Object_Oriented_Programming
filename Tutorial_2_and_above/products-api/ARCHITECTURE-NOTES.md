# Architecture Notes

## Layer audit

- A — Pass. No controller references a repository; `ProductController` only has a `ProductService` field.
- B — Pass. `ProductService` does not use `ResponseEntity`, `HttpStatus` or anything from `org.springframework.http`.
- C — Pass. Every `ProductController` method is one line that calls one `ProductService` method, and `CustomerController` only builds a fixed sample customer, with no rules.
- D — Pass. `ProductService` throws `ProductNotFoundException`, and only `GlobalExceptionHandler` turns it into a 404.
- E — Pass. The field and constructor parameter in `ProductService` have the type `ProductRepository`, not `InMemoryProductRepository`.
- F — Pass. `ProductController` and `ProductService` use constructor injection, and there is no `@Autowired` field in `src/main/java`.
- G — Pass. The only fields in the controllers, `ProductService` and `GlobalExceptionHandler` are the two `final` collaborators, `productService` and `productRepository`.
