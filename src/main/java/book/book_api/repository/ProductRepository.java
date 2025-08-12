package book.book_api.repository;

import book.book_api.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Tìm sản phẩm theo tên (không phân biệt hoa thường)
    List<Product> findByNameContainingIgnoreCase(String name);
    
    // Tìm sản phẩm theo tên với phân trang
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    // Tìm sản phẩm theo khoảng giá
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    // Tìm sản phẩm theo khoảng giá với phân trang
    Page<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
    
    // Tìm sản phẩm theo danh mục
    List<Product> findByCategoryIgnoreCase(String category);
    
    // Tìm sản phẩm còn hoạt động
    List<Product> findByIsActiveTrue();
    
    // Tìm sản phẩm còn hoạt động với phân trang
    Page<Product> findByIsActiveTrue(Pageable pageable);
    
    // Tìm sản phẩm còn tồn kho
    List<Product> findByStockQuantityGreaterThan(Integer quantity);
    
    // Tìm kiếm tổng hợp theo tên và khoảng giá
    @Query("SELECT p FROM Product p WHERE " +
           "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:category IS NULL OR LOWER(p.category) LIKE LOWER(CONCAT('%', :category, '%'))) AND " +
           "p.isActive = true")
    Page<Product> searchProducts(@Param("name") String name,
                                @Param("minPrice") BigDecimal minPrice,
                                @Param("maxPrice") BigDecimal maxPrice,
                                @Param("category") String category,
                                Pageable pageable);
    
    // Đếm số sản phẩm theo danh mục
    @Query("SELECT COUNT(p) FROM Product p WHERE p.category = :category AND p.isActive = true")
    Long countByCategory(@Param("category") String category);
    
    // Tìm sản phẩm theo ID và còn hoạt động
    Optional<Product> findByIdAndIsActiveTrue(Long id);
    
    // Tìm top sản phẩm có giá cao nhất
    @Query("SELECT p FROM Product p WHERE p.isActive = true ORDER BY p.price DESC")
    List<Product> findTopExpensiveProducts(Pageable pageable);
    
    // Tìm sản phẩm sắp hết hàng
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= :threshold AND p.isActive = true")
    List<Product> findLowStockProducts(@Param("threshold") Integer threshold);
}
