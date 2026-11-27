package ru.edu.platform.service;

import org.springframework.stereotype.Service;
import ru.edu.platform.model.*;
import ru.edu.platform.repository.*;
import ru.edu.platform.dto.*;
import java.util.*;
@Service
public class CategoryService extends CrudService<Category, CategoryDto.Input, CategoryDto.View> {
    public CategoryService(CategoryRepository repository, Lookup lookup) {
        super(repository, lookup, Category::new, "Category");
    }
    @Override protected CategoryDto.View view(Category entity) { return CategoryDto.View.from(entity); }
    @Override protected void apply(Category e, CategoryDto.Input input) {
        e.setName(input.name());
        e.setDescription(input.description());
    }
}
