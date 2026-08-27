package org.example.md04_session02_bt4.mappers;

import org.example.md04_session02_bt4.models.dtos.res.OrderResponse;
import org.example.md04_session02_bt4.models.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderResponse toResponse(Order entity);
}
