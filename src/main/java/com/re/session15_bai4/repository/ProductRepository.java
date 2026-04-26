package com.re.session15_bai4.repository;

import com.re.session15_bai4.model.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    long countByCategoryNameAndStatus(String categoryName, String status);

    @Modifying
    @Query("""
                UPDATE Product p 
                SET p.price = p.price - (p.price * :discount / 100) 
                WHERE p.categoryName = :categoryName 
                AND p.status = 'ACTIVE'
            """)
    void updatePriceByCategory(@Param("categoryName") String categoryName,
                               @Param("discount") double discount);

}