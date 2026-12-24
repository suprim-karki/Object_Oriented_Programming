package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;

@RestController 
@RequestMapping("/customers")
public class CustomerController {
    
    @Operation(summary = "Get a sample customer by ID",description = "Returns the same sample customer and address for any id, with 200 OK.")
    @GetMapping("/{id}")
    public Customer getByID(@PathVariable Long id){
        Address address = new Address("Kupandole Street","Lalitpur", "44700");
        return  new Customer(id, "Suprim Karki", "shupreem1911@gmail.com", address);
    }
}
