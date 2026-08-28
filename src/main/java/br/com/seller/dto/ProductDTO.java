package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Dados de um produto")
public record ProductDTO(

        @Schema(description = "Identificador do produto", example = "1")
        Long id,

        @NotBlank(message = "A descrição é obrigatória")
        @Schema(description = "Descrição do produto", example = "Camiseta básica", requiredMode = Schema.RequiredMode.REQUIRED)
        String description,

        @NotNull(message = "O preço é obrigatório")
        @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero")
        @Schema(description = "Preço do produto", example = "49.90", requiredMode = Schema.RequiredMode.REQUIRED)
        BigDecimal price,

        @NotNull(message = "O identificador do vendedor é obrigatório")
        @Schema(description = "Identificador do vendedor", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        Long sellerId
) {
}
