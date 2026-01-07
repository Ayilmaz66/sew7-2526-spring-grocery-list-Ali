package at.ac.tgm.service;

import at.ac.tgm.dto.GroceryItemDto;
import at.ac.tgm.entity.GroceryItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroceryListConverter {

    GroceryListConverter INSTANCE = Mappers.getMapper(GroceryListConverter.class);

    GroceryItemDto toDto(GroceryItemEntity entity);

    GroceryItemEntity toEntity(GroceryItemDto dto);

    List<GroceryItemDto> toDtoList(List<GroceryItemEntity> entities);
}
