package vendora.app.category.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import vendora.app.category.dto.CategoryResponse;
import vendora.app.category.util.CategoryRepository;
import vendora.app.util.ServiceUtil;

@Service
@RequiredArgsConstructor
public class GetCategoryById {
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public CategoryResponse execute(Long id) {
        return CategoryResponse.toCategoryResonse(ServiceUtil.findOrThrow(categoryRepository, id, "Category"));
    }
}
