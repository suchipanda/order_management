package za.co.ordermanagement.service;

import java.util.List;

import za.co.ordermanagement.service.dto.OrderDTO;

public interface OrderService {
	public OrderDTO createOrder(OrderDTO orderDto);

	public List<OrderDTO> getOrderList();

	public OrderDTO getOrderById(long id);

	public void updateOrderById(long id, OrderDTO orderDto);

	public void deleteOrderById(long id);

}
