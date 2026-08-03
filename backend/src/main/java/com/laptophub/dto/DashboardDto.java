package com.laptophub.dto; import java.math.BigDecimal; public record DashboardDto(long totalProducts,long totalUsers,long totalOrders,BigDecimal revenue,long pendingOrders,long outOfStockProducts){}
