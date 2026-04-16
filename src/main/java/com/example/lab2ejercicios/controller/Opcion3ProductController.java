package com.example.lab2ejercicios.controller;
import com.example.lab2ejercicios.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/opcion3/product")
public class Opcion3ProductController {
    private final ProductRepository productRepository;
    public Opcion3ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/search-name")
    public String searchByName(@RequestParam(required = false) String name, Model model) {
        model.addAttribute("products",
                (name == null || name.isBlank()) ? productRepository.findAll()
                        : productRepository.findByProductNameContainingIgnoreCase(name));
        return "op3-product-list";
    }

    @GetMapping("/search-price")
    public String searchByPrice(@RequestParam(required = false) Double price, Model model) {
        model.addAttribute("products",
                price == null ? productRepository.findAll()
                        : productRepository.findByUnitPriceGreaterThan(price));
        return "op3-product-list";
    }
}
