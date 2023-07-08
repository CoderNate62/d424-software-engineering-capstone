package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.domain.User;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.annotation.PostConstruct;
import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

/**
 *
 *
 *
 *
 */

@Controller
public class MainScreenControllerr {
    // private final PartRepository partRepository;
    // private final ProductRepository productRepository;'

    private PartService partService;
    private ProductService productService;
    private UserRepository userRepository;

    private List<Part> theParts;
    private List<Product> theProducts;

 /*   public MainScreenControllerr(PartRepository partRepository, ProductRepository productRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
    }*/

    public MainScreenControllerr(PartService partService, ProductService productService, UserRepository userRepository) {
        this.partService = partService;
        this.productService = productService;
        this.userRepository = userRepository;
    }

    @GetMapping("/mainscreen")
    public String listPartsandProducts(Model theModel, @Param("partkeyword") String partkeyword, @Param("productkeyword") String productkeyword, Principal principal) {

        // get the username of the logged-in user
        String loggedInUsername = principal.getName();
        User user = userRepository.findByUsername(loggedInUsername);

        theModel.addAttribute("user", user);


        List<Part> partList = partService.findByUserId(user.getId());
        theModel.addAttribute("parts", partList);
        theModel.addAttribute("partkeyword", partkeyword);

        List<Product> productList = productService.findByUserId(user.getId());
        theModel.addAttribute("products", productList);
        theModel.addAttribute("productkeyword", productkeyword);
        return "mainscreen";
    }

    @GetMapping("/about")
    public String showAboutPage(Model model, Principal principal) {
        // get the username of the logged-in user
        if (principal != null) {
            String loggedInUsername = principal.getName();
            User user = userRepository.findByUsername(loggedInUsername);
            model.addAttribute("user", user);
        }
        return "about";
    }

    @GetMapping("/addSampleInventory")
    public String addSampleInventoryAndRedirect(Principal principal) {
        addSampleInventory(principal);
        return "redirect:/mainscreen";
    }

    public void addSampleInventory(Principal principal) {
        String loggedInUsername = principal.getName();
        User user = userRepository.findByUsername(loggedInUsername);

        if (partService.findByUserId(user.getId()).isEmpty() && productService.findByUserId(user.getId()).isEmpty()) {
            // Create and save sample ingredients (parts)
            Part espresso = new Part("Espresso", 1.0, 500, 1000, 100);
            espresso.setUser(user);
            Part milk = new Part("Milk", 0.5, 1000, 5000, 100);
            milk.setUser(user);
            Part whippedCream = new Part("Whipped Cream", 0.25, 200, 1000, 20);
            whippedCream.setUser(user);
            Part chocolateSyrup = new Part("Chocolate Syrup", 0.75, 300, 1000, 50);
            chocolateSyrup.setUser(user);
            Part caramelSyrup = new Part("Caramel Syrup", 0.75, 300, 1000, 50);
            caramelSyrup.setUser(user);

            partService.save(espresso);
            partService.save(milk);
            partService.save(whippedCream);
            partService.save(chocolateSyrup);
            partService.save(caramelSyrup);

            // Create and save sample drinks (products)
            Product americano = new Product("Americano", 3.0, 10);
            americano.setUser(user);
            Product cappuccino = new Product("Cappuccino", 4.0, 12);
            cappuccino.setUser(user);
            Product mocha = new Product("Mocha", 4.5, 8);
            mocha.setUser(user);
            Product hotChocolate = new Product("Hot Chocolate", 3.5, 15);
            hotChocolate.setUser(user);
            Product caramelLatte = new Product("Caramel Latte", 4.5, 10);
            caramelLatte.setUser(user);

            productService.save(americano);
            productService.save(cappuccino);
            productService.save(mocha);
            productService.save(hotChocolate);
            productService.save(caramelLatte);
        }
    }


    @GetMapping("/buynow")
    public String buyNow(@RequestParam("productID") int productID, Model model) {
        Product product = productService.findById(productID);
        if (product != null && product.getInv() > 0) {
            product.setInv(product.getInv() - 1);
            productService.save(product);
            return "confirmation";
        }
        return "buyerror";
    }
}
