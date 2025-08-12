package book.book_api.controller;

import book.book_api.dto.ProductRequestDTO;
import book.book_api.dto.ProductResponseDTO;
import book.book_api.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Management", description = "API quản lý sản phẩm cửa hàng")
public class ProductController {
    
    private final ProductService productService;
    
    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    @Operation(summary = "Tạo sản phẩm mới", description = "Tạo một sản phẩm mới trong hệ thống")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Tạo sản phẩm thành công",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dữ liệu đầu vào không hợp lệ"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO responseDTO = productService.createProduct(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }
    
    @Operation(summary = "Lấy danh sách tất cả sản phẩm", 
               description = "Lấy danh sách sản phẩm với phân trang và sắp xếp")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lấy danh sách sản phẩm thành công"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(
            @Parameter(description = "Số trang (bắt đầu từ 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Số lượng sản phẩm mỗi trang") 
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Trường để sắp xếp") 
            @RequestParam(defaultValue = "id") String sortBy,
            @Parameter(description = "Hướng sắp xếp (asc/desc)") 
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Page<ProductResponseDTO> products = productService.getAllProducts(page, size, sortBy, sortDir);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Lấy sản phẩm theo ID", description = "Lấy thông tin chi tiết của một sản phẩm")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lấy sản phẩm thành công",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Không tìm thấy sản phẩm"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(
            @Parameter(description = "ID của sản phẩm") 
            @PathVariable Long id) {
        ProductResponseDTO responseDTO = productService.getProductById(id);
        return ResponseEntity.ok(responseDTO);
    }
    
    @Operation(summary = "Cập nhật sản phẩm", description = "Cập nhật thông tin của một sản phẩm")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cập nhật sản phẩm thành công",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dữ liệu đầu vào không hợp lệ"),
        @ApiResponse(responseCode = "404", description = "Không tìm thấy sản phẩm"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @Parameter(description = "ID của sản phẩm") 
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO responseDTO = productService.updateProduct(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }
    
    @Operation(summary = "Xóa sản phẩm", description = "Xóa một sản phẩm khỏi hệ thống (soft delete)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Xóa sản phẩm thành công"),
        @ApiResponse(responseCode = "404", description = "Không tìm thấy sản phẩm"),
        @ApiResponse(responseCode = "500", description = "Lỗi server")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @Parameter(description = "ID của sản phẩm") 
            @PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Tìm kiếm sản phẩm theo tên", description = "Tìm kiếm sản phẩm bằng tên (không phân biệt hoa thường)")
    @GetMapping("/search/name")
    public ResponseEntity<Page<ProductResponseDTO>> searchProductsByName(
            @Parameter(description = "Tên sản phẩm cần tìm") 
            @RequestParam String name,
            @Parameter(description = "Số trang (bắt đầu từ 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Số lượng sản phẩm mỗi trang") 
            @RequestParam(defaultValue = "10") int size) {
        
        Page<ProductResponseDTO> products = productService.searchProductsByName(name, page, size);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Tìm kiếm sản phẩm theo khoảng giá", description = "Tìm kiếm sản phẩm trong khoảng giá từ min đến max")
    @GetMapping("/search/price")
    public ResponseEntity<Page<ProductResponseDTO>> searchProductsByPriceRange(
            @Parameter(description = "Giá tối thiểu") 
            @RequestParam BigDecimal minPrice,
            @Parameter(description = "Giá tối đa") 
            @RequestParam BigDecimal maxPrice,
            @Parameter(description = "Số trang (bắt đầu từ 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Số lượng sản phẩm mỗi trang") 
            @RequestParam(defaultValue = "10") int size) {
        
        Page<ProductResponseDTO> products = productService.searchProductsByPriceRange(minPrice, maxPrice, page, size);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Tìm kiếm sản phẩm tổng hợp", 
               description = "Tìm kiếm sản phẩm theo tên, khoảng giá và danh mục")
    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponseDTO>> searchProducts(
            @Parameter(description = "Tên sản phẩm (tùy chọn)") 
            @RequestParam(required = false) String name,
            @Parameter(description = "Giá tối thiểu (tùy chọn)") 
            @RequestParam(required = false) BigDecimal minPrice,
            @Parameter(description = "Giá tối đa (tùy chọn)") 
            @RequestParam(required = false) BigDecimal maxPrice,
            @Parameter(description = "Danh mục (tùy chọn)") 
            @RequestParam(required = false) String category,
            @Parameter(description = "Số trang (bắt đầu từ 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Số lượng sản phẩm mỗi trang") 
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Trường để sắp xếp") 
            @RequestParam(defaultValue = "id") String sortBy,
            @Parameter(description = "Hướng sắp xếp (asc/desc)") 
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Page<ProductResponseDTO> products = productService.searchProducts(
                name, minPrice, maxPrice, category, page, size, sortBy, sortDir);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Lấy sản phẩm theo danh mục", description = "Lấy tất cả sản phẩm thuộc một danh mục")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(
            @Parameter(description = "Tên danh mục") 
            @PathVariable String category) {
        List<ProductResponseDTO> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Lấy sản phẩm sắp hết hàng", description = "Lấy danh sách sản phẩm có số lượng tồn kho thấp")
    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductResponseDTO>> getLowStockProducts(
            @Parameter(description = "Ngưỡng tồn kho") 
            @RequestParam(defaultValue = "10") Integer threshold) {
        List<ProductResponseDTO> products = productService.getLowStockProducts(threshold);
        return ResponseEntity.ok(products);
    }
    
    @Operation(summary = "Cập nhật số lượng tồn kho", description = "Cập nhật số lượng tồn kho của sản phẩm")
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductResponseDTO> updateStock(
            @Parameter(description = "ID của sản phẩm") 
            @PathVariable Long id,
            @Parameter(description = "Số lượng tồn kho mới") 
            @RequestParam Integer stock) {
        ProductResponseDTO responseDTO = productService.updateStock(id, stock);
        return ResponseEntity.ok(responseDTO);
    }
}
