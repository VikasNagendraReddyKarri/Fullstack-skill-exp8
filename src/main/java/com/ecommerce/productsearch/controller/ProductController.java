package com.ecommerce.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.productsearch.model.Product;
import com.ecommerce.productsearch.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // Insert sample products
    @PostMapping("/add")
    public String addProducts() {

        repository.save(new Product(1,"Laptop","Electronics",70000));
        repository.save(new Product(2,"Mobile","Electronics",20000));
        repository.save(new Product(3,"Shoes","Fashion",3000));
        repository.save(new Product(4,"Watch","Fashion",5000));
        repository.save(new Product(5,"Refrigerator","Home",45000));

        return "Sample products added";
    }

    // Search by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return repository.findByCategory(category);
    }

    // Filter by price range
    @GetMapping("/filter")
    public List<Product> filterByPrice(
            @RequestParam double min,
            @RequestParam double max){

        return repository.findByPriceBetween(min, max);
    }

    // Sort products by price
    @GetMapping("/sorted")
    public List<Product> sortedProducts(){
        return repository.findAllSortedByPrice();
    }

    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> expensiveProducts(@PathVariable double price){
        return repository.findExpensiveProducts(price);
    }
}
