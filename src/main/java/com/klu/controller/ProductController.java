package com.klu.controller;
import com.klu.model.Product;
import com.klu.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repo;
    
    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/search")
    public List<Product> like(@RequestParam String keyword) {
        return repo.findByNameLike("%" + keyword + "%");
    }

    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name) {
        repo.deleteByName(name);
        return "Product deleted successfully";
    }
    
    @GetMapping("/count/{category}")
    public long count(@PathVariable String category) {
        return repo.countByCategory(category);
    }
}