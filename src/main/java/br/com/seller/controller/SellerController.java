package br.com.seller.controller;

import br.com.seller.dto.SellerDTO;
import br.com.seller.dto.SellerResponseDTO;
import br.com.seller.service.SellerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sellers")
@RequiredArgsConstructor
@Tag(name = "Vendedores", description = "Operações relacionadas a vendedores")
public class SellerController {

    private final SellerService sellerService;

    @GetMapping
    @Operation(summary = "Listar vendedores", description = "Retorna todos os vendedores cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de vendedores",
            content = @Content(schema = @Schema(implementation = SellerResponseDTO.class)))
    public ResponseEntity<List<SellerResponseDTO>> findAll() {
        return ResponseEntity.ok(sellerService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar vendedor por ID", description = "Retorna um vendedor pelo identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vendedor encontrado",
                    content = @Content(schema = @Schema(implementation = SellerResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Vendedor não encontrado",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class)))
    })
    public ResponseEntity<SellerResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(sellerService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Cadastrar vendedor", description = "Registra um novo vendedor na base de dados")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vendedor cadastrado com sucesso",
                    content = @Content(schema = @Schema(implementation = SellerResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou telefone já cadastrado",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class)))
    })
    public ResponseEntity<SellerResponseDTO> create(@Valid @RequestBody SellerDTO sellerDTO) {
        SellerResponseDTO created = sellerService.create(sellerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar vendedor", description = "Atualiza os dados de um vendedor existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vendedor atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = SellerResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou telefone já cadastrado",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Vendedor não encontrado",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class)))
    })
    public ResponseEntity<SellerResponseDTO> update(@PathVariable Long id,
                                                    @Valid @RequestBody SellerDTO sellerDTO) {
        return ResponseEntity.ok(sellerService.update(id, sellerDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir vendedor", description = "Remove um vendedor da base de dados")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Vendedor excluído com sucesso"),
            @ApiResponse(responseCode = "400", description = "Vendedor possui produtos cadastrados",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Vendedor não encontrado",
                    content = @Content(schema = @Schema(implementation = br.com.seller.dto.ErrorResponseDTO.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sellerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
