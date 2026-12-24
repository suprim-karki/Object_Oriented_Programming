package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",description = "Returns every product. Responds 200 OK, with an empty list if there are none.")
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",description = "Returns one product with 200 OK. "+ "Responds 404 Not Found if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);    
    }
    
    @Operation(summary = "Add a new digital product",description = "Saves the product and returns it with 201 Created. Leave out the id so that one is assigned. "+ "Responds 400 Bad Request if the price is negative.")
    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    @Operation(summary = "Delete a product by ID",description = "Removes the product and responds 204 No Content. "+ "Responds 404 Not Found if no product has this id.")
    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)    
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name",description = "Returns products whose name contains the given text, matching upper and lower case exactly. "+ "Responds 200 OK, with an empty list if nothing matches.")
    @GetMapping("/products/search")
        public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(summary = "Get a summary of every product",description = "Returns one line of text per product with 200 OK.")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}