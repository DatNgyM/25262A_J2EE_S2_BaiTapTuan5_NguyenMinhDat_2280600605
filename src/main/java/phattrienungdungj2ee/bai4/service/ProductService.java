package phattrienungdungj2ee.bai4.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import phattrienungdungj2ee.bai4.model.Product;
import phattrienungdungj2ee.bai4.repository.ProductRepository;

import java.util.List;

/**
 * Bài 5: Service thao tác CRUD với Product qua JPA (slide 46).
 * Dùng findAllWithCategory() để load kèm category, tránh LazyInitializationException khi render view.
 */
@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    /** Lấy tất cả sản phẩm (kèm category đã fetch) */
    public List<Product> getAllProducts() {
        return productRepository.findAllWithCategory();
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product getProductById(int id) {
        return productRepository.findById((long) id).orElse(null);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById((long) id);
    }
}
