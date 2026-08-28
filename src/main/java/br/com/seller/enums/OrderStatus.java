package br.com.seller.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum OrderStatus {

    ANALYZE("Em análise"),
    ACCEPTED("Aceito"),
    PRODUCTION("Em produção"),
    REFUSED("Recusado"),
    CANCELED("Cancelado"),
    DELIVERY("Saiu para entrega"),
    FAILED_TO_SEND("Falha ao gerar pedido");

    private final String description;
}
