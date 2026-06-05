package com.example.springmvcproductmanager.web;


import com.example.springmvcproductmanager.entity.Product;
import com.example.springmvcproductmanager.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/index")
    public String index(Model model, @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        List<Product> products;
        if(keyword.isEmpty()){
            products = productRepository.findAll();
        }else {
            products = productRepository.findByNameContains(keyword);
        }

        model.addAttribute("productList", products);
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/index";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam(name = "id") Long id) {
        productRepository.deleteById(id);
        return "redirect:/index";
    }

    @GetMapping("/form")
    public String showForm(Model model, @RequestParam(name = "id", required = false) Long id) {
        Product product;
        if (id != null) {
            Optional<Product> optionalProduct = productRepository.findById(id);
            product = optionalProduct.orElseGet(Product::new);
        } else {
            product = new Product();
        }
        model.addAttribute("product", product);
        return "form";
    }

    @PostMapping("/save")
    public String saveProduct(@Valid Product product, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form";
        }
        productRepository.save(product);
        return "redirect:/index";
    }
}
