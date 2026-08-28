package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados de um vendedor")
public record SellerDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
        @Schema(description = "Nome do vendedor", example = "João Silva", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,

        @NotBlank(message = "O telefone é obrigatório")
        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        @Pattern(regexp = "^\\+?[0-9]{10,20}$", message = "Telefone inválido")
        @Schema(description = "Número de telefone do vendedor", example = "11999998888", requiredMode = Schema.RequiredMode.REQUIRED)
        String phoneNumber
) {
}
