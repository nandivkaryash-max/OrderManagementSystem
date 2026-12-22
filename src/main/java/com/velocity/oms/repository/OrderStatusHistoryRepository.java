package com.velocity.oms.repository;
import org.springframework.data.jpa.repository.JpaRepository; import com.velocity.oms.domain.OrderStatusHistory;
public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory,Long>{}
