package vendora.app.category.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;
import vendora.app.exception.BadRequestException;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class DeleteCategoryById {
    private final CategoryRepository categoryRepository;

    @Transactional()
    public String execute(Long id) {
        Category category = fetchCategory(id);
        if (category.getSubCategories() != null) {
            throw new BadRequestException("Parent category can't be deleted");
        }
        categoryRepository.delete(category);
        return "Category deleted successfully";
    }

    private Category fetchCategory(Long id) {
        return ServiceUtil.findOrThrow(categoryRepository,
                id, "Category");
    }
}
