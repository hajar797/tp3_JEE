package com.hajar.products_app.web;

import com.hajar.products_app.entities.Product;
import com.hajar.products_app.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class ProductController {

    private ProductRepository productRepository;

    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        model.addAttribute("products", productRepository.findByNameContains(keyword));
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Long id,
                         @RequestParam(defaultValue = "") String keyword) {
        productRepository.deleteById(id);
        return "redirect:/?keyword=" + keyword;
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("product", new Product());
        return "formProduct";
    }

    @PostMapping("/save")
    public String save(@Valid Product product, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) return "formProduct";
        productRepository.save(product);
        return "redirect:/";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam Long id, Model model) {
        Product product = productRepository.findById(id).orElse(null);
        model.addAttribute("product", product);
        return "formProduct";
    }
}