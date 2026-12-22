package com.velocity.oms.service;
import com.velocity.oms.domain.OrderStatus;import com.velocity.oms.dto.ApiDtos.DashboardResponse;import com.velocity.oms.repository.*;import org.springframework.stereotype.Service;
@Service public class DashboardService {
 private final OrderRepository orders;private final ProductRepository products;
 public DashboardService(OrderRepository o,ProductRepository p){orders=o;products=p;}
 public DashboardResponse summary(){return new DashboardResponse(orders.countAllOrders(),orders.paidRevenue(),orders.countByStatus(OrderStatus.PENDING),orders.countByStatus(OrderStatus.PROCESSING),orders.countByStatus(OrderStatus.SHIPPED),orders.countByStatus(OrderStatus.DELIVERED),products.findAll().stream().filter(p->p.isActive()&&p.getStockQuantity()<10).count());}
}
