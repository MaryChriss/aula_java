package br.com.fiap.aula;

import java.util.List;

public record OrderItem(
        String productId,
        int quantity
) {}
