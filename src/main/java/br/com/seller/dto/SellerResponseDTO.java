package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados de resposta de um vendedor")
public record SellerResponseDTO(

        @Schema(description = "Identificador do vendedor", example = "1")
        Long id,

        @Schema(description = "Nome do vendedor", example = "João Silva")
        String name,

        @Schema(description = "Número de telefone do vendedor", example = "11999998888")
        String phoneNumber
) {
}
