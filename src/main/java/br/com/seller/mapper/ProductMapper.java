package br.com.seller.mapper;

import br.com.seller.dto.ProductDTO;
import br.com.seller.entity.Product;
import br.com.seller.entity.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {

    default Product toEntity(ProductDTO dto, Seller seller) {
        return Product.builder()
                .description(dto.description())
                .price(dto.price())
                .seller(seller)
                .stock(true)
                .build();
    }

    default void updateEntity(Product product, ProductDTO dto, Seller seller) {
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setSeller(seller);
    }

    @Mapping(target = "sellerId", source = "seller.id")
    ProductDTO toDto(Product product);
}
