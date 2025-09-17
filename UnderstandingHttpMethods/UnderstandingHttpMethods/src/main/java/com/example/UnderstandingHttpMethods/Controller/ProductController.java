package com.example.UnderstandingHttpMethods.Controller;

import com.example.UnderstandingHttpMethods.Model.Product;
import com.example.UnderstandingHttpMethods.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @RequestMapping("/products")
    public String viewProducts(Model model){
        var products = productService.findAll();
        model.addAttribute("products",products);

        return "products.html";
    }

    @RequestMapping(path = "/products",method = RequestMethod.POST)
    public String addProduct(
            Product p,
            Model model
    ){
        productService.addProduct(p);

        var products = productService.findAll();
        model.addAttribute("products",products);

        return "products.html";

    }
}
