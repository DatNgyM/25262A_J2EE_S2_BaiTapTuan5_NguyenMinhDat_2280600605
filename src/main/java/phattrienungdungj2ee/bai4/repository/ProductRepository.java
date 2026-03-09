package phattrienungdungj2ee.bai4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import phattrienungdungj2ee.bai4.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    /** Lấy tất cả product kèm category (tránh LazyInitializationException khi render view) */
    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.category ORDER BY p.id")
    List<Product> findAllWithCategory();
}
