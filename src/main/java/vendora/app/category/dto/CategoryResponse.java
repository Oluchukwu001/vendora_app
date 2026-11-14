package vendora.app.category.dto;

import java.util.ArrayList;
import java.util.List;

import vendora.app.category.util.Category;

public record CategoryResponse(
        Long id,
        String name,
        String description,
        String categoryUrl,
        Long categoryParentId) {
    public static CategoryResponse toCategoryResonse(Category category) {
        Long parentId = category.getParentCategory() == null
                ? null
                : category.getParentCategory().getId();
        return new CategoryResponse(category.getId(),category.getName(), category.getDescription(), category.getCategoryUrl(),
                parentId);
    }
    public static  List<CategoryResponse> toCategoryResponses(List<Category> categories){
        if(categories == null){
                return new ArrayList<>();
        }
        return categories.stream().map(CategoryResponse::toCategoryResonse).toList();
    }
}
