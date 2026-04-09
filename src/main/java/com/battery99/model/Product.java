package com.battery99.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;

    private Double mrp;

    @JsonProperty("priceWith")
    @Column(name = "price_with")
    private Double priceWith;

    @JsonProperty("priceWithout")
    @Column(name = "price_without")
    private Double priceWithout;

    private String warranty;

    @JsonProperty("imgPath")
    @Column(name = "img_path")
    private String imgPath;

    // ✅ getters & setters

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getMrp() { return mrp; }
    public void setMrp(Double mrp) { this.mrp = mrp; }

    public Double getPriceWith() { return priceWith; }
    public void setPriceWith(Double priceWith) { this.priceWith = priceWith; }

    public Double getPriceWithout() { return priceWithout; }
    public void setPriceWithout(Double priceWithout) { this.priceWithout = priceWithout; }

    public String getWarranty() { return warranty; }
    public void setWarranty(String warranty) { this.warranty = warranty; }

    public String getImgPath() { return imgPath; }
    public void setImgPath(String imgPath) { this.imgPath = imgPath; }
}