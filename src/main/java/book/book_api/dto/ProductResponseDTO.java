package book.book_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "DTO phản hồi thông tin sản phẩm")
public class ProductResponseDTO {
    
    @Schema(description = "ID sản phẩm", example = "1")
    private Long id;
    
    @Schema(description = "Tên sản phẩm", example = "iPhone 15 Pro")
    private String name;
    
    @Schema(description = "Mô tả sản phẩm", example = "Điện thoại thông minh cao cấp với camera 48MP")
    private String description;
    
    @Schema(description = "Giá sản phẩm", example = "29999000")
    private BigDecimal price;
    
    @Schema(description = "Số lượng tồn kho", example = "100")
    private Integer stockQuantity;
    
    @Schema(description = "Danh mục sản phẩm", example = "Điện thoại")
    private String category;
    
    @Schema(description = "Trạng thái hoạt động", example = "true")
    private Boolean isActive;
    
    @Schema(description = "Thời gian tạo", example = "2024-01-15T10:30:00")
    private LocalDateTime createdAt;
    
    @Schema(description = "Thời gian cập nhật cuối", example = "2024-01-15T15:45:00")
    private LocalDateTime updatedAt;
    
    // Constructors
    public ProductResponseDTO() {
    }
    
    public ProductResponseDTO(Long id, String name, String description, BigDecimal price, 
                             Integer stockQuantity, String category, Boolean isActive,
                             LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.category = category;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public Integer getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
