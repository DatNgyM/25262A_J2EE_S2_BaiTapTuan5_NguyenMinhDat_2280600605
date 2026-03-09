package phattrienungdungj2ee.bai4.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import phattrienungdungj2ee.bai4.model.Category;
import phattrienungdungj2ee.bai4.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    public Category getCategoryById(Integer id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public void deleteCategory(Integer id) {
        categoryRepository.deleteById(id);
    }

    /** Giữ tên get() để tương thích controller cũ nếu cần */
    public Category get(int id) {
        return getCategoryById(id);
    }

    public List<Category> getAll() {
        return getAllCategories();
    }
}
