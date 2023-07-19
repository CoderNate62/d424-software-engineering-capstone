package com.example.demo.controllers;

import com.example.demo.domain.*;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import com.example.demo.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDateTime;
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
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private SaleService saleService;

    private List<Part> theParts;
    private List<Product> theProducts;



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


        List<Part> partList = partService.findByUserIdAndKeyword(user.getId(), partkeyword);
        theModel.addAttribute("parts", partList);
        theModel.addAttribute("partkeyword", partkeyword);

        List<Product> productList = productService.findByUserIdAndKeyword(user.getId(), productkeyword);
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

    @GetMapping("/reports")
    public String showReportPage(Model model, Principal principal) {
        // get the username of the logged-in user
        if (principal != null) {
            String loggedInUsername = principal.getName();
            User user = userRepository.findByUsername(loggedInUsername);
            model.addAttribute("user", user);
        }
        return "reports";
    }

    @GetMapping("/addSampleInventory")
    public String addSampleInventoryAndRedirect(@RequestParam String inventoryType, Principal principal) {
        addSampleInventory(inventoryType, principal);
        return "redirect:/mainscreen";
    }

    public void addSampleInventory(String inventoryType, Principal principal) {
        String loggedInUsername = principal.getName();
        User user = userRepository.findByUsername(loggedInUsername);

        if (partService.findByUserId(user.getId()).isEmpty() && productService.findByUserId(user.getId()).isEmpty()) {
            switch(inventoryType) {
                case "coffeeshop":

                    // Add coffee shop inventory

                    // Sample coffee shop parts (ingredients)

                    InhousePart espresso = new InhousePart("Espresso", 1.0, 500, 1000, 100);
                    espresso.setUser(user);
                    InhousePart milk = new InhousePart("Milk", 0.5, 1000, 5000, 100);
                    milk.setUser(user);
                    InhousePart whippedCream = new InhousePart("Whipped Cream", 0.25, 200, 1000, 20);
                    whippedCream.setUser(user);
                    InhousePart chocolateSyrup = new InhousePart("Chocolate Syrup", 0.75, 300, 1000, 50);
                    chocolateSyrup.setUser(user);
                    InhousePart caramelSyrup = new InhousePart("Caramel Syrup", 0.75, 300, 1000, 50);
                    caramelSyrup.setUser(user);

                    partService.save(espresso);
                    partService.save(milk);
                    partService.save(whippedCream);
                    partService.save(chocolateSyrup);
                    partService.save(caramelSyrup);

                    // Sample coffee drinks (products)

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

                    break;
                case "restaurant":

                    // Add restaurant inventory

                    // Sample restaurant parts (ingredients)

                    InhousePart cheese = new InhousePart("Cheese", 0.1, 500, 1000, 100);
                    cheese.setUser(user);
                    InhousePart bun = new InhousePart("Bun", 0.15, 1000, 5000, 100);
                    bun.setUser(user);
                    InhousePart hamburger = new InhousePart("Hamburger", 0.25, 200, 1000, 20);
                    hamburger.setUser(user);
                    InhousePart pizzaDough = new InhousePart("Pizza Dough", 0.75, 300, 1000, 50);
                    pizzaDough.setUser(user);
                    InhousePart pepperoni = new InhousePart("Pepperoni", 0.05, 300, 1000, 50);
                    pepperoni.setUser(user);

                    partService.save(cheese);
                    partService.save(bun);
                    partService.save(hamburger);
                    partService.save(pizzaDough);
                    partService.save(pepperoni);

                    // Sample foods (products)

                    Product cheeseburger = new Product("Cheeseburger", 6.0, 10);
                    cheeseburger.setUser(user);
                    Product fries = new Product("French Fries", 2.5, 12);
                    fries.setUser(user);
                    Product hamburgerNoCheese = new Product("Hamburger", 5.5, 8);
                    hamburgerNoCheese.setUser(user);
                    Product pizzaPepperoni = new Product("Pepperoni Pizza", 6.5, 15);
                    pizzaPepperoni.setUser(user);
                    Product pizzaCheese = new Product("Cheese Pizza", 5.7, 10);
                    pizzaCheese.setUser(user);

                    productService.save(cheeseburger);
                    productService.save(fries);
                    productService.save(hamburgerNoCheese);
                    productService.save(pizzaPepperoni);
                    productService.save(pizzaCheese);

                    break;
                case "bakery":

                    // Add bakery inventory

                    // Sample bakery parts (ingredients)

                    InhousePart flour = new InhousePart("Flour", 0.1, 500, 1000, 100);
                    flour.setUser(user);
                    InhousePart sugar = new InhousePart("Sugar", 0.15, 1000, 5000, 100);
                    sugar.setUser(user);
                    InhousePart butter = new InhousePart("Butter", 0.25, 200, 1000, 20);
                    butter.setUser(user);
                    InhousePart eggs = new InhousePart("Eggs", 0.75, 300, 1000, 50);
                    eggs.setUser(user);
                    InhousePart bakingPowder = new InhousePart("Baking Powder", 0.12, 300, 1000, 50);
                    bakingPowder.setUser(user);

                    partService.save(flour);
                    partService.save(sugar);
                    partService.save(butter);
                    partService.save(eggs);
                    partService.save(bakingPowder);

                    // Sample bakery items (products)

                    Product bread = new Product("Bread", 3.0, 10);
                    bread.setUser(user);
                    Product cake = new Product("Cake", 6.5, 12);
                    cake.setUser(user);
                    Product cookies = new Product("Cookies", 5.0, 8);
                    cookies.setUser(user);
                    Product muffins = new Product("Muffins", 5.5, 15);
                    muffins.setUser(user);
                    Product pastry = new Product("Pastry", 6.0, 10);
                    pastry.setUser(user);

                    productService.save(bread);
                    productService.save(cake);
                    productService.save(cookies);
                    productService.save(muffins);
                    productService.save(pastry);

                    break;
                case "bar":

                    // Add bar inventory

                    // Sample bar parts (ingredients)

                    InhousePart vodka = new InhousePart("Vodka", 0.15, 500, 1000, 100);
                    vodka.setUser(user);
                    InhousePart rum  = new InhousePart("Rum", 0.25, 1000, 5000, 100);
                    rum.setUser(user);
                    InhousePart gin = new InhousePart("Gin", 0.20, 200, 1000, 20);
                    gin.setUser(user);
                    InhousePart tonicWater = new InhousePart("Tonic Water", 0.20, 300, 1000, 50);
                    tonicWater.setUser(user);
                    InhousePart lime = new InhousePart("Lime", 0.10, 300, 1000, 50);
                    lime.setUser(user);

                    partService.save(vodka);
                    partService.save(rum);
                    partService.save(gin);
                    partService.save(tonicWater);
                    partService.save(lime);

                    // Sample bar drinks (products)

                    Product vodkaTonic = new Product("Vodka Tonic", 4.0, 10);
                    vodkaTonic.setUser(user);
                    Product ginTonic = new Product("Gin and Tonic", 4.5, 12);
                    ginTonic.setUser(user);
                    Product rumCoke = new Product("Rum and Coke", 5.0, 8);
                    rumCoke.setUser(user);
                    Product moscowMule = new Product("Moscow Mule", 5.5, 15);
                    moscowMule.setUser(user);
                    Product mojito = new Product("Mojito", 6.0, 10);
                    mojito.setUser(user);

                    productService.save(vodkaTonic);
                    productService.save(ginTonic);
                    productService.save(rumCoke);
                    productService.save(moscowMule);
                    productService.save(mojito);

                    break;
            }
        }
    }


    @GetMapping("/buynow")
    public String buyNow(@RequestParam("productID") int productID, Model model, Principal principal) {
        Product product = productService.findById(productID);
        if (product != null && product.getInv() > 0) {
            product.setInv(product.getInv() - 1);
            productService.save(product);

            // get the user who made the sale
            String loggedInUsername = principal.getName();
            User user = userRepository.findByUsername(loggedInUsername);

            // create and save the sale
            Sale newSale = new Sale();
            newSale.setProduct(product);
            newSale.setUser(user);
            newSale.setQuantity(1);
            newSale.setSalePrice(BigDecimal.valueOf(product.getPrice()));
            newSale.setSaleDateTime(LocalDateTime.now()); // record the sale time
            saleService.saveSale(newSale);

            return "confirmation";
        }
        return "buyerror";
    }
}
