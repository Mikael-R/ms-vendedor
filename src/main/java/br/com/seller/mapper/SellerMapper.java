package br.com.seller.mapper;

import br.com.seller.dto.ProductDTO;
import br.com.seller.dto.SellerDTO;
import br.com.seller.dto.SellerResponseDTO;
import br.com.seller.entity.Product;
import br.com.seller.entity.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SellerMapper {

    Seller toEntity(SellerDTO dto);

    SellerResponseDTO toResponseDto(Seller seller);

    @Mapping(target = "sellerId", source = "seller.id")
    ProductDTO toDto(Product product);
}
