package book.book_api.dto;

import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "DTO để tạo mới hoặc cập nhật sản phẩm")
public class ProductRequestDTO {
    
    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 255, message = "Tên sản phẩm không được vượt quá 255 ký tự")
    @Schema(description = "Tên sản phẩm", example = "iPhone 15 Pro", required = true)
    private String name;
    
    @Size(max = 1000, message = "Mô tả không được vượt quá 1000 ký tự")
    @Schema(description = "Mô tả sản phẩm", example = "Điện thoại thông minh cao cấp với camera 48MP")
    private String description;
    
    @NotNull(message = "Giá sản phẩm không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá sản phẩm phải lớn hơn 0")
    @Schema(description = "Giá sản phẩm", example = "29999000", required = true)
    private BigDecimal price;
    
    @Min(value = 0, message = "Số lượng tồn kho không được âm")
    @Schema(description = "Số lượng tồn kho", example = "100")
    private Integer stockQuantity = 0;
    
    @Size(max = 100, message = "Danh mục không được vượt quá 100 ký tự")
    @Schema(description = "Danh mục sản phẩm", example = "Điện thoại")
    private String category;
    
    @Schema(description = "Trạng thái hoạt động", example = "true")
    private Boolean isActive = true;
    
    // Constructors
    public ProductRequestDTO() {
    }
    
    public ProductRequestDTO(String name, String description, BigDecimal price, Integer stockQuantity, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.category = category;
    }
    
    // Getters and Setters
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
}
