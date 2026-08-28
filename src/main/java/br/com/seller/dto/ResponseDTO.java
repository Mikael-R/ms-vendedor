package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resposta padrão de sucesso da API")
public record ResponseDTO(

        @Schema(description = "Código HTTP da resposta", example = "201")
        Integer statusCode,

        @Schema(description = "Mensagem descritiva da resposta", example = "Vendedor cadastrado com sucesso")
        String message
) {
}
