package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Vendedor com sua lista de produtos")
public record SellerProductsDTO(

        @Schema(description = "Nome do vendedor", example = "João Silva")
        String name,

        @Schema(description = "Lista de produtos do vendedor")
        List<ProductDTO> products
) {
}
