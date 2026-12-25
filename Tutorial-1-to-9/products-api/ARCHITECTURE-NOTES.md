# Architecture Notes

## Layer audit

- A — Pass. No controller references a repository; `ProductController` only has a `ProductService` field.
- B — Pass. `ProductService` does not use `ResponseEntity`, `HttpStatus` or anything from `org.springframework.http`.
- C — Pass. Every `ProductController` method is one line that calls one `ProductService` method, and `CustomerController` only builds a fixed sample customer, with no rules.
- D — Pass. `ProductService` throws `ProductNotFoundException`, and only `GlobalExceptionHandler` turns it into a 404.
- E — Pass. The field and constructor parameter in `ProductService` have the type `ProductRepository`, not `InMemoryProductRepository`.
- F — Pass. `ProductController` and `ProductService` use constructor injection, and there is no `@Autowired` field in `src/main/java`.
- G — Pass. The only fields in the controllers, `ProductService` and `GlobalExceptionHandler` are the two `final` collaborators, `productService` and `productRepository`.


## Architecture rationale

### 1. Name the architecture

The application uses a three-layer architecture. `ProductController` handles HTTP only. `ProductService` holds the application logic, such as throwing `ProductNotFoundException` when an id does not exist. `InMemoryProductRepository` stores products in a `HashMap` behind the `ProductRepository` interface.

### 2. Justify it with a quality

Coupling between the service and storage is low because the `ProductService` constructor asks for a `ProductRepository`, not an `InMemoryProductRepository`. Spring supplies the object through Dependency Injection. Cohesion is high because each class has one job: only `GlobalExceptionHandler` decides that a missing product becomes a 404.

### 3. Show the evidence

Figure 1 (`docs/diagrams/class-diagram.png`) shows the service pointing at the interface, and Figure 2 (`docs/diagrams/post-sequence.png`) shows `POST /products` passing through every layer. `ProductServiceTest` replaces the repository with a Mockito mock and runs without Spring. The layer audit above records seven passes, and Figure 3 (`docs/images/swagger-summaries.png`) shows the documented endpoints.

### 4. State the trade-off

Storage is in memory to keep the scope on object-oriented design. The cost is that added products are lost on restart, and two running copies of the application would not share data. Moving to a database would need a new class that implements `ProductRepository`, plus database settings, but no change to the logic in `ProductService`.

## Self-audit

| LO | Evidence | Status |
|---|---|---|
| LO1 | `Product` (abstract, private fields, price check), `DigitalProduct`, `PhysicalProduct`, `Discountable`, `ProductService.getAllSummaries` | Done |
| LO2 | 200, 201 and 204 in `ProductController`, 404 in `GlobalExceptionHandler`, constructor injection | Done |
| LO3 | Layer audit above, `ProductRepository`, 20 tests in `src/test/java`, but no `@WebMvcTest` | Missing |
| LO4 | Rationale above and `TESTING-NOTES.md`, but no sustainability and ethics points | Missing |
| LO5 | `docs/diagrams`, `docs/images`, Git history, but no AI-use notes | Missing |

## Still to do

- Improve the codes
