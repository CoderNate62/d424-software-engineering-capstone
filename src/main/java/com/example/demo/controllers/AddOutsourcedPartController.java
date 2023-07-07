package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.demo.exceptions.InvalidInventoryException;

import javax.validation.Valid;
import java.security.Principal;

/**
 *
 *
 *
 *
 */
@Controller
public class AddOutsourcedPartController {
    @Autowired
    private ApplicationContext context;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/showFormAddOutPart")
    public String showFormAddOutsourcedPart(Model theModel){
        Part part=new OutsourcedPart();
        theModel.addAttribute("outsourcedpart",part);
        return "OutsourcedPartForm";
    }

    @PostMapping("/showFormAddOutPart")
    public String submitForm(@Valid @ModelAttribute("outsourcedpart") OutsourcedPart part, BindingResult bindingResult, Model theModel, Principal principal){
        theModel.addAttribute("outsourcedpart",part);
        if(bindingResult.hasErrors()){
            return "OutsourcedPartForm";
        }
        else {
            if (part.getInv() < part.getMinInv() || part.getInv() > part.getMaxInv()) {
                throw new InvalidInventoryException("Inventory should be between Min and Max Inventory values.");
            }

            OutsourcedPartService repo=context.getBean(OutsourcedPartServiceImpl.class);
            OutsourcedPart op=repo.findById((int)part.getId());
            if(op!=null)part.setProducts(op.getProducts());

            // get the username of the logged-in user
            String loggedInUsername = principal.getName();
            User user = userRepository.findByUsername(loggedInUsername);

            // set the user for the part
            part.setUser(user);

            repo.save(part);
            return "confirmationaddpart";
        }
    }

    @ExceptionHandler(InvalidInventoryException.class)
    public String handleInvalidInventoryException(InvalidInventoryException exception, Model model) {
        model.addAttribute("errorMessage", exception.getMessage());
        return "inventory_error";
    }


}
