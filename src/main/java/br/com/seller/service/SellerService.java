package br.com.seller.service;

import br.com.seller.dto.SellerDTO;
import br.com.seller.dto.SellerResponseDTO;
import br.com.seller.entity.Seller;
import br.com.seller.exception.BusinessException;
import br.com.seller.exception.ResourceNotFoundException;
import br.com.seller.mapper.SellerMapper;
import br.com.seller.repository.ProductRepository;
import br.com.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SellerService {

    private final SellerRepository sellerRepository;
    private final ProductRepository productRepository;
    private final SellerMapper sellerMapper;

    @Transactional(readOnly = true)
    public List<SellerResponseDTO> findAll() {
        return sellerRepository.findAll().stream()
                .map(sellerMapper::toResponseDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public SellerResponseDTO findById(Long id) {
        return sellerMapper.toResponseDto(getSellerOrThrow(id));
    }

    @Transactional
    public SellerResponseDTO create(SellerDTO sellerDTO) {
        validatePhoneUniqueness(sellerDTO.phoneNumber(), null);
        Seller seller = sellerMapper.toEntity(sellerDTO);
        return sellerMapper.toResponseDto(sellerRepository.save(seller));
    }

    @Transactional
    public SellerResponseDTO update(Long id, SellerDTO sellerDTO) {
        Seller seller = getSellerOrThrow(id);
        validatePhoneUniqueness(sellerDTO.phoneNumber(), id);
        seller.setName(sellerDTO.name());
        seller.setPhoneNumber(sellerDTO.phoneNumber());
        return sellerMapper.toResponseDto(sellerRepository.save(seller));
    }

    @Transactional
    public void delete(Long id) {
        Seller seller = getSellerOrThrow(id);
        if (productRepository.existsBySeller_Id(id)) {
            throw new BusinessException("Não é possível excluir vendedor com produtos cadastrados");
        }
        sellerRepository.delete(seller);
    }

    private Seller getSellerOrThrow(Long id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendedor não encontrado"));
    }

    private void validatePhoneUniqueness(String phoneNumber, Long excludeId) {
        boolean exists = excludeId == null
                ? sellerRepository.existsByPhoneNumber(phoneNumber)
                : sellerRepository.existsByPhoneNumberAndIdNot(phoneNumber, excludeId);

        if (exists) {
            throw new BusinessException("Telefone já cadastrado");
        }
    }
}
