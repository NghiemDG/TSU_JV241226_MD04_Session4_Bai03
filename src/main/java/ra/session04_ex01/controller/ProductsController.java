package ra.session04_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.session04_ex01.model.Product;
import ra.session04_ex01.service.ProductService;

@Controller
public class ProductsController {
    @Autowired
    private ProductService productService;
    @RequestMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.findAll());
        return "listProduct";
    }
}
