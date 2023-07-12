package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.domain.ProductPart;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductPartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.example.demo.exceptions.InvalidInventoryException; //Importing exceptions, specifically for Min/Max inventory

/**
 *
 *
 *
 *
 */

@Service
public class PartServiceImpl implements PartService{
    @Autowired
        private PartRepository partRepository;

    @Autowired
    private ProductPartRepository productPartRepository;

    private ProductRepository productRepository;

        @Autowired
    public PartServiceImpl(PartRepository partRepository) {
        this.partRepository = partRepository;
            this.productRepository = productRepository;
    }

    @Override
    public List<Part> findAll() {
        return (List<Part>) partRepository.findAll();
    }
    public List<Part> listAll(String keyword){
        if(keyword !=null){
            return partRepository.findByNameContaining(keyword);
        }
        return (List<Part>) partRepository.findAll();
    }
    @Override
    public Part findById(int theId) {
        Long theIdl=(long)theId;
        Optional<Part> result = partRepository.findById(theIdl);

        Part thePart = null;

        if (result.isPresent()) {
            thePart = result.get();
        }
        else {
            // we didn't find the part id
            throw new RuntimeException("Did not find part id - " + theId);
        }

        return thePart;
    }

    @Override
    public List<Part> findByUserId(Long userId) {
        return partRepository.findByUserId(userId);
    }

    @Override
    public void deleteById(int theId) {
        Long theIdl=(long)theId;
        partRepository.deleteById(theIdl);
    }

    @Override
    public void save(Part thePart) {
        if (thePart.getInv() < thePart.getMinInv() || thePart.getInv() > thePart.getMaxInv()) {
            throw new InvalidInventoryException("Inventory should be between minimum and maximum inventory values.");
        }
        partRepository.save(thePart);
    }

    public void updateProductInv(Product product, int newInv) {
        int quantityChange = product.getInv() - newInv;

        for (ProductPart productPart : product.getProductParts()) {
            int currentQuantity = productPart.getQuantity();
            productPart.setQuantity(currentQuantity - quantityChange);
            productPartRepository.save(productPart);
        }

        product.setInv(newInv);
        productRepository.save(product);
    }

    @Override
    public List<Part> findByUserIdAndKeyword(Long userId, String keyword) {
        List<Part> parts = partRepository.findByUserId(userId);
        if(keyword != null && !keyword.isEmpty()) {
            parts = parts.stream()
                    .filter(part -> part.getName().toLowerCase().contains(keyword.toLowerCase()))
                    .collect(Collectors.toList());
        }
        return parts;
    }


}
