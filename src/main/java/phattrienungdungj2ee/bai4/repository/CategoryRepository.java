package phattrienungdungj2ee.bai4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import phattrienungdungj2ee.bai4.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
