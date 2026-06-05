package com.example.springmvcproductmanager.web;


import com.example.springmvcproductmanager.entity.Product;
import com.example.springmvcproductmanager.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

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
        return "redirect:/user/index";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam(name = "id") Long id) {
        productRepository.deleteById(id);
        return "redirect:/index";
    }
}
