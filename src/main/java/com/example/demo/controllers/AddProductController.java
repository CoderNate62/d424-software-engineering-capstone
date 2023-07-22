package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.domain.ProductPart;
import com.example.demo.domain.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.repositories.ProductPartRepository;
import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.transaction.Transactional;
import javax.validation.Valid;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.demo.exceptions.InvalidInventoryException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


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
    private SaleService saleService;
    @Autowired
    private PartService partService;
    @Autowired
    private ProductPartService productPartService;
    @Autowired
    private ProductPartRepository productPartRepository;
    @Autowired
    private HttpSession session;
    private List<Part> theParts;
    private static Product product1;
    private Product product;

    @GetMapping("/showFormAddProduct")
    public String showFormAddPart(Model theModel, Principal principal) {

        List<ProductPart> productParts = new ArrayList<>();
        theModel.addAttribute("productParts", productParts);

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
    public String submitForm(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model theModel, Principal principal, RedirectAttributes redirectAttributes) {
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

            // Set the user for the product
            product.setUser(user);

            productService.save(product);

            // Add product id to the flash attributes
            redirectAttributes.addFlashAttribute("productId", product.getId());
            redirectAttributes.addFlashAttribute("productName", product.getName());

            if(product.getId()!=0) {
                Product product2 = repo.findById((int) product.getId());
                if(product.getInv()- product2.getInv()>0) {
                    for (Part p : product2.getParts()) {
                        int inv = p.getInv();

                        // Fetch the ProductPart relationship for this part
                        ProductPart productPart = productPartService.findByProductIdAndPartId(product2.getId(), p.getId());
                        if (productPart == null) {
                            throw new RuntimeException("No ProductPart found for product id " + product2.getId() + " and part id " + p.getId());
                        }

                        // Subtract the correct amount from the part's inventory
                        int quantityInProduct = productPart.getQuantity();
                        int reductionInInventory = (product.getInv() - product2.getInv()) * quantityInProduct;
                        p.setInv(inv - reductionInInventory);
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

    @GetMapping("/showFormEditProduct")
    public String showFormEditPart(Model theModel, Principal principal) {

        List<ProductPart> productParts = new ArrayList<>();
        theModel.addAttribute("productParts", productParts);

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

    @PostMapping("/showFormEditProduct")
    public String submitEditForm(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model theModel, Principal principal, RedirectAttributes redirectAttributes) {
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

            //Fetch the quantity of the old product
            Product product2 = repo.findById((int) product.getId());

            // Add product id to the flash attributes
            redirectAttributes.addFlashAttribute("productId", product.getId());
            redirectAttributes.addFlashAttribute("productName", product.getName());

            if(product.getId()!=0) {

                if(product.getInv()- product2.getInv()>0) {
                    for (Part p : product2.getParts()) {
                        int inv = p.getInv();

                        // Fetch the ProductPart relationship for this part
                        ProductPart productPart = productPartService.findByProductIdAndPartId(product2.getId(), p.getId());
                        if (productPart == null) {
                            throw new RuntimeException("No ProductPart found for product id " + product2.getId() + " and part id " + p.getId());
                        }

                        // Subtract the correct amount from the part's inventory
                        int quantityInProduct = productPart.getQuantity();

                        int reductionInInventory = (product.getInv() - product2.getInv()) * quantityInProduct;

                        p.setInv(inv - reductionInInventory);
                        partService.save(p);

                        Part updatedPart = partService.findById((int) p.getId());
                    }
                }
            }
            else{
                product.setInv(0);
            }

            // Set the user for the product
            product.setUser(user);

            productService.save(product);
            return "confirmationeditproduct";
        }
    }

    @GetMapping("/step1")
    public String showFormForAddStep1(Model theModel) {
        Product theProduct = new Product();
        theModel.addAttribute("product", theProduct);
        return "productFormAdd1";
    }



    @GetMapping("/showProductFormForUpdate")
    public String showProductFormForUpdate(@RequestParam("productID") int theId, Model theModel, Principal principal) {

        List<ProductPart> productParts = productPartService.findByProductId((long) theId);
        theModel.addAttribute("productParts", productParts);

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

    @Transactional
    @GetMapping("/deleteproduct")
    public String deleteProduct(@RequestParam("productID") int theId, Model theModel) {
        // Convert theId to Long as the productHasSales method expects a Long.
        Long productId = Long.valueOf(theId);

        if (saleService.productHasSales(productId)) {
            theModel.addAttribute("errorMessage", "Cannot delete product because it has associated sales.");
            return "deleteproducterrorsales";
        } else {
            Product product2 = productService.findById(theId);
            for (Part part : product2.getParts()) {
                part.getProducts().remove(product2);
                partService.save(part);
            }
            product2.getParts().removeAll(product2.getParts());
            productService.save(product2);
            productService.deleteById(theId);

            return "confirmationdeleteproduct";
        }
    }

    @PostMapping("/associatepart")
    public String associatePart(@Valid @RequestParam("partID") int theID, @RequestParam("quantity") int quantity, Model theModel, Principal principal){

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        // find part by ID
        Part part = partService.findById(theID);

        // create and save product-part relationship
        ProductPart productPart = new ProductPart(product1, part, quantity);
        productPartService.save(productPart);

        // associate product and part
        product1.getParts().add(part);
        part.getProducts().add(product1);

        // save product and part
        productService.save(product1);
        partService.save(part);

        // find and add available parts
        List<Part>availParts=new ArrayList<>();
        for(Part p: partService.findByUserId(user.getId())){
            if(!product1.getParts().contains(p)) availParts.add(p);
        }

        // update assparts and productParts in the model
        theModel.addAttribute("assparts", product1.getParts());
        theModel.addAttribute("productParts", productPartService.findByProductId(product1.getId()));

        // add availparts to the model
        theModel.addAttribute("availparts",availParts);

        // add product to the model
        theModel.addAttribute("product", product1);

        return "productForm";
    }


    @GetMapping("/removepart")
    public String removePart(@RequestParam("partID") int theID, Model theModel, Principal principal){

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        ProductPart productPart = productPartRepository.findByProductIdAndPartId(product1.getId(), partService.findById(theID).getId());
        productPartRepository.delete(productPart);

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
        return "redirect:/showProductFormForUpdate?productID=" + product1.getId();
    }

    @PostMapping("/updatepartquantity")
    public String updatePartQuantity(@RequestParam("productID") Long productId, @RequestParam("partID") Long partId, @RequestParam("quantity") int quantity, Model theModel, Principal principal) {

        // get logged-in user
        User user = userRepository.findByUsername(principal.getName());

        ProductPart productPart = productPartService.findByProductIdAndPartId(productId, partId);
        productPart.setQuantity(quantity);
        productPartService.save(productPart);

        return "redirect:/showProductFormForUpdate?productID=" + productId;
    }

    @ExceptionHandler(InvalidInventoryException.class)
    public String handleInvalidInventoryException(InvalidInventoryException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        return "errorPage";
    }
}
