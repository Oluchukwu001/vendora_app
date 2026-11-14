package vendora.app.category.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vendora.app.category.dto.CategoryResponse;
import vendora.app.category.util.Category;
import vendora.app.category.util.CategoryRepository;

@Service
@RequiredArgsConstructor
public class CategorySearch {

    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> searchCategory(
            String name,
            String description,
            Long categoryParentId) {

        Specification<Category> specification = Specification.unrestricted();

        specification = specification
                .and(CategorySpecification.hasDescription(description))
                .and(CategorySpecification.isActive())
                .and(CategorySpecification.hasName(name))
                .and(CategorySpecification.hasParentId(categoryParentId));

        return CategoryResponse.toCategoryResponses(
                categoryRepository.findAll(specification));
    }
}
