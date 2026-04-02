package com.ecommerce.productapp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
    private ProductRepository productRepository;

    // ADD a product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // GET all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET products by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return productRepository.findByCategory(category);
    }

    // GET products by price range
    @GetMapping("/filter")
    public List<Product> getByPriceRange(@RequestParam double min,
                                          @RequestParam double max) {
        return productRepository.findByPriceBetween(min, max);
    }

    // GET all products sorted by price
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return productRepository.findAllSortedByPrice();
    }

    // GET products above a price
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price) {
        return productRepository.findExpensiveProducts(price);
    }
}
