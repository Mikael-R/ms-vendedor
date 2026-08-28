package br.com.seller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Resposta padrão de erro da API")
public record ErrorResponseDTO(

        @Schema(description = "Caminho da requisição que gerou o erro", example = "/api/v1/sellers")
        String apiPath,

        @Schema(description = "Código HTTP do erro", example = "400")
        Integer httpStatusCode,

        @Schema(description = "Mensagem descritiva do erro", example = "Telefone já cadastrado")
        String errorMessage,

        @Schema(description = "Data e hora em que o erro ocorreu", example = "2026-08-27T20:00:00")
        LocalDateTime errorTime
) {
}
