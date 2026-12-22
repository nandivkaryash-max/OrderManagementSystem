package com.velocity.oms.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="order_status_history")
public class OrderStatusHistory {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id",nullable=false) private CustomerOrder order;
 @Column(name="previous_status") private String previousStatus;
 @Column(name="new_status",nullable=false) private String newStatus;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="changed_by",nullable=false) private User changedBy;
 private String note;
 @Column(name="changed_at",insertable=false,updatable=false) private Instant changedAt;
 protected OrderStatusHistory(){}
 public OrderStatusHistory(CustomerOrder order,String previous,String next,User user,String note){this.order=order;this.previousStatus=previous;this.newStatus=next;this.changedBy=user;this.note=note;}
}
