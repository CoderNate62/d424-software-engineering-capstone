package com.example.demo.domain;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

/**
 *
 *
 *
 *
 */
@Entity
@DiscriminatorValue("1")
public class InhousePart extends Part{

    public InhousePart() {
    }

    public InhousePart(String name, double price, int inv, Integer maxInv, Integer minInv) {
        super(name, price, inv, maxInv, minInv);
    }
}
