package vendora.app.category.dto;

public record CategoryRequest(
        String name,
        String description,
        String categoryUrl,
        Long categoryParentId,
        Long storeId) {
}