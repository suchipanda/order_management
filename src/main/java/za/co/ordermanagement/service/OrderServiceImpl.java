package za.co.ordermanagement.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.co.ordermanagement.dao.OrderDAO;
import za.co.ordermanagement.dao.entity.Order;
import za.co.ordermanagement.exception.OrderException;
import za.co.ordermanagement.service.dto.ItemDTO;
import za.co.ordermanagement.service.dto.OrderDTO;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	OrderDAO orderDAO;

	@Override
	public OrderDTO createOrder(OrderDTO orderDto) {
		valiadtePayload(orderDto);
		Order order = OrderUtil.constructOrderEntity(orderDto);

		order = orderDAO.save(order);
		orderDto.setId(String.valueOf(order.getId()));

		return orderDto;
	}

	// validate create order payload
	private void valiadtePayload(OrderDTO orderDto) {
		if (orderDto.getAmount() <= 0) {
			new OrderException("Invalid amount");
		}
		if (orderDto.getItemList().size() > 1) {
			for (ItemDTO item : orderDto.getItemList()) {
				if (item.getName().isBlank() || item.getName() == null) {
					new OrderException("Name doesn't exists");
				}
				if (item.getPrice() <= 0) {
					new OrderException("Price value doesn't exists");
				}
				if (item.getCategory().getName().isBlank()) {
					new OrderException("Category name doesn't exists");
				}
			}
		} else {
			new OrderException("Item List is empty");
		}
	}

	@Override
	public OrderDTO getOrderById(long id) {
		if (id < 1) {
			new OrderException("Invalid user id " + id);
		}

		Order order = orderDAO.findById(id).orElse(null);
		OrderDTO orderDTO = OrderUtil.convertOrderToOrderDto(order);

		return orderDTO;
	}

	@Override
	public List<OrderDTO> getOrderList() {
		List<OrderDTO> orderDtoList = new ArrayList<>();

		List<Order> orderList = orderDAO.findAll();
		orderList.forEach(order -> {
			OrderDTO orderDTO = OrderUtil.convertOrderToOrderDto(order);
			orderDtoList.add(orderDTO);
		});

		return orderDtoList;
	}

	@Override
	public void updateOrderById(long id, OrderDTO orderDto) {
		if (id < 1) {
			new OrderException("Can't update with invalid id " + id);
		}
		Order order = orderDAO.findById(id).orElse(null);

		if (order != null) {
			order = OrderUtil.constructOrderEntity(orderDto);
			orderDAO.save(order);
		} else {
			new OrderException("order can't be updated");
		}
	}

	@Override
	public void deleteOrderById(long id) {
		if (id < 1) {
			new OrderException("Can't delete invalid order id " + id);
		}
		orderDAO.deleteById(id);
	}

}
