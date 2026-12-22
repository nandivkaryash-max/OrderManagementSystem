package com.velocity.oms.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String sku;
 @Column(columnDefinition="TEXT") private String description;
 @Column(nullable=false) private String category;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @Column(name="stock_quantity",nullable=false) private int stockQuantity;
 private boolean active=true;
 @Column(name="created_at",insertable=false,updatable=false) private Instant createdAt;
 @Column(name="updated_at",insertable=false,updatable=false) private Instant updatedAt;
 protected Product(){}
 public Product(String name,String sku,String description,String category,BigDecimal price,int stock){this.name=name;this.sku=sku;this.description=description;this.category=category;this.price=price;this.stockQuantity=stock;}
 public Long getId(){return id;} public String getName(){return name;} public String getSku(){return sku;}
 public String getDescription(){return description;} public String getCategory(){return category;} public BigDecimal getPrice(){return price;}
 public int getStockQuantity(){return stockQuantity;} public boolean isActive(){return active;}
 public void update(String name,String description,String category,BigDecimal price,int stock,boolean active){this.name=name;this.description=description;this.category=category;this.price=price;this.stockQuantity=stock;this.active=active;}
 public void reserve(int qty){if(qty<=0||stockQuantity<qty)throw new IllegalArgumentException("Insufficient stock for "+name);stockQuantity-=qty;}
 public void restock(int qty){stockQuantity+=qty;}
}
