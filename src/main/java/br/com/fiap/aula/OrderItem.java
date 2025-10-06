package br.com.fiap.aula;

import java.util.List;

public record OrderCreatedMessage(
        String orderId,
        String clientId,
        List<OrderItem> items
) {}


public record OrderItem(
        String productId,
        int quantity
) {}