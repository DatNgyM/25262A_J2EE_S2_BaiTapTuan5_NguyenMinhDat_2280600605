package phattrienungdungj2ee.bai4.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import phattrienungdungj2ee.bai4.model.Category;
import phattrienungdungj2ee.bai4.repository.CategoryRepository;

import java.util.ArrayList;

@Component
public class DataLoader implements CommandLineRunner {
    private final CategoryRepository categoryRepository;

    public DataLoader(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            categoryRepository.save(new Category(null, "Điện thoại", new ArrayList<>()));
            categoryRepository.save(new Category(null, "Laptop", new ArrayList<>()));
        }
    }
}
