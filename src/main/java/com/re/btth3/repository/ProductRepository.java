package com.re.btth3.repository;

import com.re.btth3.entity.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    @Query("select p.quantity from Product p where p.sku = :sku")
    Long findQuantityBySku(@Param("sku") String sku);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int incrementQuantity(@Param("sku") String sku, @Param("quantity") long quantity);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku")
    int decrementQuantity(@Param("sku") String sku, @Param("quantity") long quantity);

    List<Product> findByQuantityLessThan(Long threshold);
}

