package br.com.seller.service;

import br.com.seller.dto.ProductDTO;
import br.com.seller.entity.Product;
import br.com.seller.entity.Seller;
import br.com.seller.exception.ResourceNotFoundException;
import br.com.seller.mapper.ProductMapper;
import br.com.seller.repository.ProductRepository;
import br.com.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductDTO> findAll(Long sellerId) {
        List<Product> products = sellerId != null
                ? productRepository.findBySeller_Id(sellerId)
                : productRepository.findAll();
        return products.stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        return productMapper.toDto(getProductOrThrow(id));
    }

    @Transactional
    public ProductDTO create(ProductDTO productDTO) {
        Seller seller = getSellerOrThrow(productDTO.sellerId());
        Product product = productMapper.toEntity(productDTO, seller);
        return productMapper.toDto(productRepository.save(product));
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO productDTO) {
        Product product = getProductOrThrow(id);
        Seller seller = getSellerOrThrow(productDTO.sellerId());
        productMapper.updateEntity(product, productDTO, seller);
        return productMapper.toDto(productRepository.save(product));
    }

    @Transactional
    public void delete(Long id) {
        Product product = getProductOrThrow(id);
        productRepository.delete(product);
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }

    private Seller getSellerOrThrow(Long id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendedor não encontrado"));
    }
}
