package com.velocity.oms.service;
import com.velocity.oms.domain.*;import com.velocity.oms.dto.ApiDtos.*;import com.velocity.oms.repository.*;import java.math.*;import java.util.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service
public class OrderService {
 private final OrderRepository orders;private final ProductRepository products;private final UserRepository users;private final OrderStatusHistoryRepository history;
 public OrderService(OrderRepository o,ProductRepository p,UserRepository u,OrderStatusHistoryRepository h){orders=o;products=p;users=u;history=h;}
 @Transactional public OrderResponse create(String email,CreateOrderRequest req){
  User customer=users.findByEmail(email).orElseThrow();Map<Long,Integer> qty=new LinkedHashMap<>();for(var line:req.items())qty.merge(line.productId(),line.quantity(),Integer::sum);
  BigDecimal subtotal=BigDecimal.ZERO;List<Product> selected=new ArrayList<>();
  for(var e:qty.entrySet()){Product p=products.findById(e.getKey()).orElseThrow(()->new IllegalArgumentException("Product not found: "+e.getKey()));if(!p.isActive())throw new IllegalArgumentException("Product is inactive: "+p.getName());if(p.getStockQuantity()<e.getValue())throw new IllegalArgumentException("Insufficient stock for "+p.getName());selected.add(p);subtotal=subtotal.add(p.getPrice().multiply(BigDecimal.valueOf(e.getValue())));}
  BigDecimal tax=subtotal.multiply(new BigDecimal("0.18")).setScale(2,RoundingMode.HALF_UP);CustomerOrder order=new CustomerOrder("VEL-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(),customer,subtotal,tax,subtotal.add(tax),req.shippingAddress());
  for(int i=0;i<selected.size();i++){Product p=selected.get(i);int n=qty.get(p.getId());p.reserve(n);order.addItem(new OrderItem(p,n));}
  orders.save(order);history.save(new OrderStatusHistory(order,null,"PENDING",customer,"Order placed"));return dto(order);
 }
 @Transactional(readOnly=true) public List<OrderResponse> mine(String email){User u=users.findByEmail(email).orElseThrow();return orders.findByCustomerIdOrderByIdDesc(u.getId()).stream().map(this::dto).toList();}
 @Transactional(readOnly=true) public List<OrderResponse> all(){return orders.findAll(Sort.by(Sort.Direction.DESC,"id")).stream().map(this::dto).toList();}
 @Transactional public OrderResponse changeStatus(Long id,StatusRequest req,String email){CustomerOrder o=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));OrderStatus old=o.getStatus(),next=req.status();
  boolean valid=switch(old){case PENDING->next==OrderStatus.CONFIRMED||next==OrderStatus.CANCELLED;case CONFIRMED->next==OrderStatus.PROCESSING||next==OrderStatus.CANCELLED;case PROCESSING->next==OrderStatus.SHIPPED;case SHIPPED->next==OrderStatus.DELIVERED;default->false;};
  if(!valid)throw new IllegalArgumentException("Invalid order transition: "+old+" → "+next);
  if(next==OrderStatus.CANCELLED)for(OrderItem i:o.getItems())products.findById(i.getProductId()).orElseThrow().restock(i.getQuantity());
  o.setStatus(next);User actor=users.findByEmail(email).orElseThrow();history.save(new OrderStatusHistory(o,old.name(),next.name(),actor,req.note()));return dto(o);
 }
 @Transactional public OrderResponse cancel(Long id,String email){CustomerOrder o=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));User actor=users.findByEmail(email).orElseThrow();if(!o.getCustomer().getId().equals(actor.getId())&&actor.getRole()!=Role.ADMIN)throw new org.springframework.security.access.AccessDeniedException("Not your order");return changeStatus(id,new StatusRequest(OrderStatus.CANCELLED,"Cancelled by customer"),email);}
 private OrderResponse dto(CustomerOrder o){return new OrderResponse(o.getId(),o.getOrderNumber(),o.getCustomer().getFullName(),o.getCustomer().getEmail(),o.getStatus().name(),o.getSubtotal(),o.getTax(),o.getTotal(),o.getShippingAddress(),o.getPaymentStatus().name(),o.getCreatedAt(),o.getItems().stream().map(i->new OrderItemResponse(i.getProductId(),i.getProductName(),i.getUnitPrice(),i.getQuantity(),i.getLineTotal())).toList());}
}
