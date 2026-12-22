package com.velocity.oms.repository;
import com.velocity.oms.domain.*; import java.util.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long>{
 List<CustomerOrder> findByCustomerIdOrderByIdDesc(Long customerId);
 @Query("select count(o) from CustomerOrder o") long countAllOrders();
 @Query("select coalesce(sum(o.total),0) from CustomerOrder o where o.paymentStatus = com.velocity.oms.domain.PaymentStatus.PAID") java.math.BigDecimal paidRevenue();
 long countByStatus(OrderStatus status);
}
