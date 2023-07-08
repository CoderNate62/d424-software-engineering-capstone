package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.domain.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.demo.exceptions.InvalidInventoryException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


/**
 *
 *
 *
 *
 */
@Controller
public class AddProductController {
    @Autowired

    private UserRepository userRepository;
    @Autowired
    private ProductService productService;
    @Autowired
    private PartService partService;
    private List<Part> theParts;
    private static Product product1;
    private Product product;

    @GetMapping("/showFormAddProduct")
    public String showFormAddPart(Model theModel, Principal principal) {

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        theModel.addAttribute("parts", partService.findByUserId(user.getId()));
        product = new Product();
        product1=product;
        theModel.addAttribute("product", product);

        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findByUserId(user.getId())){
            if(!product.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        theModel.addAttribute("assparts",product.getParts());
        return "productForm";
    }

    @PostMapping("/showFormAddProduct")
    public String submitForm(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model theModel, Principal principal) {
        theModel.addAttribute("product", product);

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        if(bindingResult.hasErrors()){
            Product product2=productService.findById((int)product.getId());
            theModel.addAttribute("parts", partService.findByUserId(user.getId()));
            List<Part>availParts=new ArrayList<>();
            for(Part p: partService.findByUserId(user.getId())){
                if(!product2.getParts().contains(p))availParts.add(p);
            }
            theModel.addAttribute("availparts",availParts);
            theModel.addAttribute("assparts",product2.getParts());
            return "productForm";
        }

        else {
            ProductService repo = productService;
            if(product.getId()!=0) {
                Product product2 = repo.findById((int) product.getId());
                if(product.getInv()- product2.getInv()>0) {
                    for (Part p : product2.getParts()) {
                        int inv = p.getInv();
                        p.setInv(inv - (product.getInv() - product2.getInv()));
                        partService.save(p);
                    }
                }
            }
            else{
                product.setInv(0);
            }

            // Set the user for the product
            product.setUser(user);

            productService.save(product);
            return "confirmationaddproduct";
        }
    }

    @GetMapping("/showProductFormForUpdate")
    public String showProductFormForUpdate(@RequestParam("productID") int theId, Model theModel, Principal principal) {

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        Product theProduct = productService.findById(theId);
        product1=theProduct;
    //    this.product=product;
        //set the employ as a model attibute to prepopulate the form
        theModel.addAttribute("product", theProduct);
        theModel.addAttribute("assparts",theProduct.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findByUserId(user.getId())){
            if(!theProduct.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        //send over to our form
        return "productForm";
    }

    @GetMapping("/deleteproduct")
    public String deleteProduct(@RequestParam("productID") int theId, Model theModel) {
        Product product2=productService.findById(theId);
        for(Part part:product2.getParts()){
            part.getProducts().remove(product2);
            partService.save(part);
        }
        product2.getParts().removeAll(product2.getParts());
        productService.save(product2);
        productService.deleteById(theId);

        return "confirmationdeleteproduct";
    }

    @GetMapping("/associatepart")
    public String associatePart(@Valid @RequestParam("partID") int theID, Model theModel, Principal principal){

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        product1.getParts().add(partService.findById(theID));
        partService.findById(theID).getProducts().add(product1);
        partService.save(partService.findById(theID));
        productService.save(product1);
        partService.save(partService.findById(theID));
        theModel.addAttribute("product", product1);
        theModel.addAttribute("assparts",product1.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findByUserId(user.getId())){
            if(!product1.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        return "productForm";}
 //        return "confirmationassocpart";

    @GetMapping("/removepart")
    public String removePart(@RequestParam("partID") int theID, Model theModel, Principal principal){

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        product1.getParts().remove(partService.findById(theID));
        partService.findById(theID).getProducts().remove(product1);
        productService.save(product1);
        partService.save(partService.findById(theID));
        theModel.addAttribute("product", product1);
        theModel.addAttribute("assparts",product1.getParts());
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findByUserId(user.getId())){
            if(!product1.getParts().contains(p))availParts.add(p);
        }
        theModel.addAttribute("availparts",availParts);
        return "productForm";
    }

    @ExceptionHandler(InvalidInventoryException.class)
    public String handleInvalidInventoryException(InvalidInventoryException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        return "errorPage";
    }
}
