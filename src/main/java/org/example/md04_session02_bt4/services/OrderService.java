package org.example.md04_session02_bt4.services;

import lombok.RequiredArgsConstructor;
import org.example.md04_session02_bt4.exceptions.ResourceNotFoundException;
import org.example.md04_session02_bt4.mappers.OrderMapper;
import org.example.md04_session02_bt4.models.dtos.res.OrderResponse;
import org.example.md04_session02_bt4.models.entities.Order;
import org.example.md04_session02_bt4.repositories.IOrderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final IOrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order voi id " + id + " khong ton tai tren he thong!"));
        return orderMapper.toResponse(order);
    }
}
