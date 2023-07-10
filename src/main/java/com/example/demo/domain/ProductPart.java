package com.example.demo.domain;

import javax.persistence.*;

@Entity
@Table(name = "product_part")
public class ProductPart {

    @ManyToOne
    @JoinColumn(name = "part_id")
    private Part part;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "quantity")
    private Integer quantity;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    public ProductPart() {
    }

    public ProductPart(Product product, Part part, Integer quantity) {
        this.product = product;
        this.part = part;
        this.quantity = quantity;
    }

    // getters and setters here

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

