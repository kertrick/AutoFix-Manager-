package com.autofix.service;

import com.autofix.dto.CreateOrderItemRequest;
import com.autofix.dto.OrderItemResponse;
import com.autofix.dto.OrderSummaryResponse;
import com.autofix.exception.NotFoundException;
import com.autofix.model.ItemType;
import com.autofix.model.Order;
import com.autofix.model.OrderItem;
import com.autofix.repository.OrderItemRepository;
import com.autofix.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderItemService {

    private OrderItemRepository orderItemRepository;
    private OrderRepository orderRepository;

    public OrderItemService(OrderItemRepository orderItemRepository, OrderRepository orderRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderItemResponse addItem(Long orderId, CreateOrderItemRequest request) {

        Optional<Order> found = orderRepository.findById(orderId);

        if (found.isPresent()) {
            Order order = found.get();

            OrderItem item = new OrderItem();
            item.setType(request.getType());
            item.setName(request.getName());
            item.setQuantity(request.getQuantity());
            item.setUnitPrice(request.getUnitPrice());
            item.setOrder(order);

            orderItemRepository.save(item);
            return toResponse(item);
        } else {
            throw new NotFoundException("Order with id " + orderId + " not found");
        }
    }

    public List<OrderItemResponse> getItems(Long orderId) {
        Optional<Order> found = orderRepository.findById(orderId);

        if (found.isEmpty()) {
            throw new NotFoundException("Order with id" + orderId + " not found");
        }

        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);

        List<OrderItemResponse> result = new ArrayList<>();
        for (OrderItem item : items) {
            result.add(toResponse(item));
        }
        return result;
    }

    private OrderItemResponse toResponse(OrderItem item) {
        OrderItemResponse response = new OrderItemResponse();
        response.setId(item.getId());
        response.setType(item.getType());
        response.setName(item.getName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setTotal(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        return response;
    }

    private OrderItem findItem(Long orderId, Long itemId) {
        Optional<OrderItem> found = orderItemRepository.findById(itemId);
        if (found.isEmpty()) {
            throw new NotFoundException("Item with this id " + itemId + " not found");
        }

        OrderItem item = found.get();
        if (!item.getOrder().getId().equals(orderId)) {
            throw new NotFoundException("Item not found in this order");
        }

        return item;
    }

    @Transactional
    public OrderItemResponse updateItem(Long orderId, Long itemId, CreateOrderItemRequest request) {
        OrderItem item = findItem(orderId, itemId);
        item.setType(request.getType());
        item.setName(request.getName());
        item.setQuantity(request.getQuantity());
        item.setUnitPrice(request.getUnitPrice());
        item = orderItemRepository.save(item);

        return toResponse(item);
    }

    @Transactional
    public void deleteItem(Long orderId, Long itemId) {
        OrderItem item = findItem(orderId , itemId);
        orderItemRepository.delete(item);
    }

    @Transactional(readOnly = true)
    public OrderSummaryResponse getSummary(Long orderId) {
        Optional<Order> found = orderRepository.findById(orderId);

        if (found.isEmpty()) {
            throw new NotFoundException("Order with id " + orderId + " not found");
        }

        BigDecimal partsTotal = BigDecimal.ZERO;
        BigDecimal laborTotal = BigDecimal.ZERO;
        BigDecimal total = BigDecimal.ZERO;

        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        List<OrderItemResponse> itemResponses = new ArrayList<>();

        for (OrderItem item : items) {
            OrderItemResponse response = toResponse(item);
            itemResponses.add(response);
            if (item.getType() == ItemType.PART) {
                partsTotal = partsTotal.add(response.getTotal());
            } else {
                laborTotal = laborTotal.add(response.getTotal());
            }
        }
        total = partsTotal.add(laborTotal);

        OrderSummaryResponse summary = new OrderSummaryResponse();
        summary.setOrderId(orderId);
        summary.setItems(itemResponses);
        summary.setPartsTotal(partsTotal);
        summary.setLaborTotal(laborTotal);
        summary.setTotal(total);
        return summary;
    }
}
