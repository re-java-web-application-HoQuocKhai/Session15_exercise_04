package com.re.exercise_04.service;

import com.re.exercise_04.exception.InvalidDiscountException;
import com.re.exercise_04.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public String updateCategoryPrice(String categoryName, double discountPercentage) {
        
        // Bẫy 1: Dữ liệu tính toán âm hoặc vượt quá 100%
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new InvalidDiscountException("Phần trăm giảm giá không hợp lệ (phải từ 0 đến 100)");
        }

        // Bẫy 2: Danh mục rỗng hoặc không có sản phẩm ACTIVE
        boolean exists = productRepository.existsByCategoryAndStatus(categoryName, "ACTIVE");
        if (!exists) {
            return "Không tìm thấy sản phẩm nào để cập nhật";
        }

        // Thực hiện cập nhật hàng loạt (Giải pháp 2)
        int updatedCount = productRepository.updatePriceByCategoryAndStatus(categoryName, discountPercentage);

        return "Cập nhật thành công giá cho " + updatedCount + " sản phẩm thuộc danh mục " + categoryName;
    }
}
