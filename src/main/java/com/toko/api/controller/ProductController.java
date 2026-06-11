package com.toko.api.controller;

import com.toko.api.model.Product;
import com.toko.api.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @GetMapping("/test123")
    public String test123() {
        return "controller hidup";
    }
    
    // GET ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET BY ID
    //@GetMapping("/{id}")
    //public Product getProductById(@PathVariable Long id) {
    //    return productService.getProductById(id);
    //}
    
    //@GetMapping("/{id}")
    //public String getProductById(@PathVariable Long id) {
    //    return "ID = " + id;
    //}
    
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable("id") Long id) {
        return productService.getProductById(id);
    }

    // CREATE
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // UPDATE
    //@PutMapping("/{id}")
    //public Product updateProduct(
    //        @PathVariable Long id,
    //        @RequestBody Product product) {

    //    return productService.updateProduct(id, product);
    //}
    
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable("id") Long id,
            @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }

    // DELETE
    //@DeleteMapping("/{id}")
    //public void deleteProduct(@PathVariable Long id) {
    //    productService.deleteProduct(id);
    //}
    
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
    }
}