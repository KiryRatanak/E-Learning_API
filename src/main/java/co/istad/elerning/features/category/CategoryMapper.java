package co.istad.elerning.features.category;

import co.istad.elerning.features.category.dto.CategoryRequest;
import co.istad.elerning.features.category.dto.CategoryResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isDeleted", constant = "false")
    @Mapping(target = "courses", ignore = true)
    Category fromRequestToEntity(CategoryRequest request);

    CategoryResponse fromEntityToResponse(Category category);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
//    @Mapping(target = "courses", ignore = true)
//    void updateEntityFromRequest(@MappingTarget Category category, CategoryRequest request);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(@MappingTarget Category category, CategoryRequest request);

}