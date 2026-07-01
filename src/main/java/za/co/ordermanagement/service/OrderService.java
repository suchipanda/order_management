package za.co.ordermanagement.service;

import java.util.List;

import za.co.ordermanagement.dto.OrderDTO;
import za.co.ordermanagement.entity.Order;

public interface OrderService {
	public OrderDTO createOrder(OrderDTO orderDto);
	public List<Order> getOrderList();
	public OrderDTO getOrderById(long id);
	public Order updateOrder();
	public Order deleteOrderById();
	

}
