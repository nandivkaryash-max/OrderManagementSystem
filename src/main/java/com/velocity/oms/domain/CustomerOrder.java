package com.velocity.oms.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="order_number",nullable=false,unique=true) private String orderNumber;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="customer_id",nullable=false) private User customer;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private OrderStatus status;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal subtotal;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal tax;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total;
 @Column(name="shipping_address",nullable=false,length=500) private String shippingAddress;
 @Enumerated(EnumType.STRING) @Column(name="payment_status",nullable=false) private PaymentStatus paymentStatus;
 @Column(name="created_at",insertable=false,updatable=false) private Instant createdAt;
 @Column(name="updated_at",insertable=false,updatable=false) private Instant updatedAt;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 protected CustomerOrder(){}
 public CustomerOrder(String number,User customer,BigDecimal subtotal,BigDecimal tax,BigDecimal total,String address){this.orderNumber=number;this.customer=customer;this.subtotal=subtotal;this.tax=tax;this.total=total;this.shippingAddress=address;this.status=OrderStatus.PENDING;this.paymentStatus=PaymentStatus.UNPAID;}
 public void addItem(OrderItem item){items.add(item);item.setOrder(this);}
 public Long getId(){return id;} public String getOrderNumber(){return orderNumber;} public User getCustomer(){return customer;}
 public OrderStatus getStatus(){return status;} public BigDecimal getSubtotal(){return subtotal;} public BigDecimal getTax(){return tax;}
 public BigDecimal getTotal(){return total;} public String getShippingAddress(){return shippingAddress;} public PaymentStatus getPaymentStatus(){return paymentStatus;}
 public Instant getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;}
 public void setStatus(OrderStatus status){this.status=status;}
}
