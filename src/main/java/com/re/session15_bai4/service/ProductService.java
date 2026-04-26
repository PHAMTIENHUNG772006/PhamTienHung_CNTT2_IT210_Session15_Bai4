package com.re.session15_bai4.service;

import com.re.session15_bai4.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public String applyDiscount(String categoryName, double discount) {


        if (discount <= 0 || discount > 100) {
            throw new RuntimeException("Phần trăm giảm giá không hợp lệ");
        }


        long count = productRepository
                .countByCategoryNameAndStatus(categoryName, "ACTIVE");

        if (count == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }


        productRepository.updatePriceByCategory(categoryName, discount);
        return "Đã cập nhật";
    }
}