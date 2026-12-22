package com.velocity.oms.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.Instant; import java.util.List;
import com.velocity.oms.domain.*;
public final class ApiDtos {
 private ApiDtos(){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 public record RegisterRequest(@NotBlank @Size(min=2,max=120) String fullName,@Email @NotBlank String email,@Size(min=8) String password){}
 public record AuthResponse(String token,Long userId,String fullName,String email,String role){}
 public record ProductRequest(@NotBlank String name,@NotBlank String sku,String description,@NotBlank String category,@NotNull @DecimalMin("0.01") BigDecimal price,@Min(0) int stockQuantity,boolean active){}
 public record ProductResponse(Long id,String name,String sku,String description,String category,BigDecimal price,int stockQuantity,boolean active){}
 public record OrderLineRequest(@NotNull Long productId,@Min(1) @Max(100) int quantity){}
 public record CreateOrderRequest(@NotEmpty List<OrderLineRequest> items,@NotBlank @Size(max=500) String shippingAddress){}
 public record OrderItemResponse(Long productId,String productName,BigDecimal unitPrice,int quantity,BigDecimal lineTotal){}
 public record OrderResponse(Long id,String orderNumber,String customerName,String customerEmail,String status,BigDecimal subtotal,BigDecimal tax,BigDecimal total,String shippingAddress,String paymentStatus,Instant createdAt,List<OrderItemResponse> items){}
 public record StatusRequest(@NotNull OrderStatus status,@Size(max=500) String note){}
 public record DashboardResponse(long totalOrders,BigDecimal paidRevenue,long pendingOrders,long processingOrders,long shippedOrders,long deliveredOrders,long lowStockProducts){}
}
