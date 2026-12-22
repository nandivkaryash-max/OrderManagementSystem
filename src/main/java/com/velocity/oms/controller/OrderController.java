package com.velocity.oms.controller;
import com.velocity.oms.dto.ApiDtos.*;import com.velocity.oms.service.OrderService;import jakarta.validation.Valid;import java.util.List;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/orders")
public class OrderController {private final OrderService service;public OrderController(OrderService s){service=s;}
 @PostMapping public OrderResponse create(@Valid @RequestBody CreateOrderRequest r,Authentication a){return service.create(a.getName(),r);}
 @GetMapping("/my") public List<OrderResponse> mine(Authentication a){return service.mine(a.getName());}
 @GetMapping public List<OrderResponse> all(){return service.all();}
 @PatchMapping("/{id}/status") public OrderResponse status(@PathVariable Long id,@Valid @RequestBody StatusRequest r,Authentication a){return service.changeStatus(id,r,a.getName());}
 @PatchMapping("/{id}/cancel") public OrderResponse cancel(@PathVariable Long id,Authentication a){return service.cancel(id,a.getName());}
}
