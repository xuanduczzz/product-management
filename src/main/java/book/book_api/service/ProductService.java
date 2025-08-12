package book.book_api.service;

import book.book_api.dto.ProductRequestDTO;
import book.book_api.dto.ProductResponseDTO;
import book.book_api.entity.Product;
import book.book_api.exception.ResourceNotFoundException;
import book.book_api.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService {
    
    private final ProductRepository productRepository;
    
    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    // Tạo sản phẩm mới
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = new Product();
        mapRequestToEntity(requestDTO, product);
        
        Product savedProduct = productRepository.save(product);
        return mapEntityToResponse(savedProduct);
    }
    
    // Lấy tất cả sản phẩm với phân trang
    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> getAllProducts(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                   Sort.by(sortBy).descending() : 
                   Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.findByIsActiveTrue(pageable);
        
        return productPage.map(this::mapEntityToResponse);
    }
    
    // Lấy sản phẩm theo ID
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));
        
        return mapEntityToResponse(product);
    }
    
    // Cập nhật sản phẩm
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        Product existingProduct = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));
        
        mapRequestToEntity(requestDTO, existingProduct);
        Product updatedProduct = productRepository.save(existingProduct);
        
        return mapEntityToResponse(updatedProduct);
    }
    
    // Xóa sản phẩm (soft delete)
    public void deleteProduct(Long id) {
        Product product = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));
        
        product.setIsActive(false);
        productRepository.save(product);
    }
    
    // Tìm kiếm sản phẩm theo tên
    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> searchProductsByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepository.findByNameContainingIgnoreCase(name, pageable);
        
        return productPage.map(this::mapEntityToResponse);
    }
    
    // Tìm kiếm sản phẩm theo khoảng giá
    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> searchProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepository.findByPriceBetween(minPrice, maxPrice, pageable);
        
        return productPage.map(this::mapEntityToResponse);
    }
    
    // Tìm kiếm sản phẩm tổng hợp
    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> searchProducts(String name, BigDecimal minPrice, BigDecimal maxPrice, 
                                                  String category, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                   Sort.by(sortBy).descending() : 
                   Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.searchProducts(name, minPrice, maxPrice, category, pageable);
        
        return productPage.map(this::mapEntityToResponse);
    }
    
    // Lấy sản phẩm theo danh mục
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByCategory(String category) {
        List<Product> products = productRepository.findByCategoryIgnoreCase(category);
        return products.stream()
                      .map(this::mapEntityToResponse)
                      .collect(Collectors.toList());
    }
    
    // Lấy sản phẩm sắp hết hàng
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getLowStockProducts(Integer threshold) {
        List<Product> products = productRepository.findLowStockProducts(threshold);
        return products.stream()
                      .map(this::mapEntityToResponse)
                      .collect(Collectors.toList());
    }
    
    // Cập nhật số lượng tồn kho
    public ProductResponseDTO updateStock(Long id, Integer newStock) {
        Product product = productRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với ID: " + id));
        
        product.setStockQuantity(newStock);
        Product updatedProduct = productRepository.save(product);
        
        return mapEntityToResponse(updatedProduct);
    }
    
    // Helper methods để chuyển đổi giữa Entity và DTO
    private void mapRequestToEntity(ProductRequestDTO requestDTO, Product product) {
        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setStockQuantity(requestDTO.getStockQuantity());
        product.setCategory(requestDTO.getCategory());
        product.setIsActive(requestDTO.getIsActive());
    }
    
    private ProductResponseDTO mapEntityToResponse(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getCategory(),
                product.getIsActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
