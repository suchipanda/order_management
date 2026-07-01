package za.co.ordermanagement.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties.Json;
import org.springframework.stereotype.Service;

import tools.jackson.databind.ObjectMapper;
import za.co.ordermanagement.dao.OrderDAO;
import za.co.ordermanagement.dto.CategoryDTO;
import za.co.ordermanagement.dto.ItemDTO;
import za.co.ordermanagement.dto.OrderDTO;
import za.co.ordermanagement.entity.Category;
import za.co.ordermanagement.entity.Item;
import za.co.ordermanagement.entity.Order;
import za.co.ordermanagement.exception.OrderException;

@Service
public class OrderServiceImpl implements OrderService {
	private ObjectMapper objectMapper = new ObjectMapper();
	@Autowired
	OrderDAO orderDAO;
	
	@Override
	public OrderDTO createOrder(OrderDTO orderDto) {
		valiadtePayload(orderDto);
		Order order = constructOrderEntity(orderDto);
		
		System.out.println("@@@@@@@@@@ Order :"+objectMapper.writeValueAsString(order));
		order = orderDAO.save(order);
		orderDto.setId(String.valueOf(order.getId()));
		
		return orderDto;		
	}
	
	private Order constructOrderEntity(OrderDTO orderDto) {
		Order order= new Order();
		order.setAmount(orderDto.getAmount());
		
		List<Item> itemList = new ArrayList<>();
		
		orderDto.getItemList().forEach(itemDTO -> {
			Item item = new Item();
			item.setName(itemDTO.getName());
			item.setPrice(itemDTO.getPrice());
			
			Category category = new Category();
			category.setName(itemDTO.getCategory().getName());
			item.setCategory(category);
			
			itemList.add(item);			
		});
		
		order.setItemList(itemList);			
		order.setDate(LocalDate.now());
		
		return order;
		
		
	}
	//validate create order payload
	private void valiadtePayload(OrderDTO orderDto) {
		if(orderDto.getAmount() <= 0) {
			new OrderException("Invalid amount");			
		}
		if(orderDto.getItemList().size()>1) {
			for(ItemDTO item : orderDto.getItemList()) {
				if(item.getName().isBlank() || item.getName() == null) {
					new OrderException("Name doesn't exists");
				}
				if(item.getPrice()<=0) {
					new OrderException("Price value doesn't exists");
				}
				if(item.getCategory().getName().isBlank()) {
					new OrderException("Category name doesn't exists");
				}				
			}			
		}else {
			new OrderException("Item List is empty");
		}
		
		System.out.println("@@@@Create order service payload validation successful");
		
	}
	
	@Override
	public OrderDTO getOrderById(long id) {
		OrderDTO orderDTO = new OrderDTO();
		
		if (id < 1) {
			new OrderException("Invalid order Id " +id);			
		}
		
		Optional<Order> order = orderDAO.findById(id);
		
		if(order.isPresent()) {
			orderDTO.setId(String.valueOf(order.get().getId()));
			orderDTO.setAmount(order.get().getAmount());
			orderDTO.setDate(order.get().getDate());
			
			List<ItemDTO> itemDtoList = new ArrayList<>();
			
			order.get().getItemList().forEach(item -> {
				ItemDTO itemDTO = new ItemDTO();
				itemDTO.setId(String.valueOf(item.getId()));
				itemDTO.setName(item.getName());
				itemDTO.setPrice(item.getPrice());
				
				CategoryDTO categoryDTO = new CategoryDTO();
				categoryDTO.setId(String.valueOf(item.getCategory().getId()));
				categoryDTO.setName(item.getCategory().getName());
				
				itemDTO.setCategory(categoryDTO);
				
				itemDtoList.add(itemDTO);				
			
			});
			orderDTO.setItemList(itemDtoList);		
		}		
		return orderDTO;
	}

	@Override
	public List<Order> getOrderList() {
		
		return null;
	}
	@Override
	public Order updateOrder() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Order deleteOrderById() {
		// TODO Auto-generated method stub
		return null;
	}

	

	
}
