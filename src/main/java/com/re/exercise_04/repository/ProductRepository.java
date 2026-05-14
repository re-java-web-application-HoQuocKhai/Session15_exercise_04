package com.re.exercise_04.repository;

import com.re.exercise_04.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Solution 1: Dùng cho trường hợp lấy list lên RAM
    List<Product> findByCategoryAndStatus(String category, String status);

    // Solution 2: Custom Query với @Modifying (Lựa chọn tối ưu cho 50.000 bản ghi)
    @Modifying(clearAutomatically = true)
    @Query("UPDATE Product p SET p.price = p.price - (p.price * :discount / 100) " +
           "WHERE p.category = :category AND p.status = 'ACTIVE'")
    int updatePriceByCategoryAndStatus(@Param("category") String category, 
                                      @Param("discount") double discount);

    // Bẫy 2: Kiểm tra sự tồn tại của sản phẩm trong danh mục có trạng thái ACTIVE
    boolean existsByCategoryAndStatus(String category, String status);
}
