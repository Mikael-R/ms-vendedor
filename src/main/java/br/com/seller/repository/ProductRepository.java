package br.com.seller.repository;

import br.com.seller.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findBySeller_Id(Long sellerId);

    boolean existsBySeller_Id(Long sellerId);
}
