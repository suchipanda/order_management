package za.co.ordermanagement.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import za.co.ordermanagement.dao.entity.Category;
import za.co.ordermanagement.dao.entity.Item;
import za.co.ordermanagement.dao.entity.Order;
import za.co.ordermanagement.service.dto.CategoryDTO;
import za.co.ordermanagement.service.dto.ItemDTO;
import za.co.ordermanagement.service.dto.OrderDTO;

public class OrderUtil {

	public static OrderDTO convertOrderToOrderDto(Order order) {

		OrderDTO orderDTO = new OrderDTO();

		if (order != null) {
			orderDTO.setId(String.valueOf(order.getId()));
			orderDTO.setAmount(order.getAmount());
			orderDTO.setDate(order.getDate());

			List<ItemDTO> itemDtoList = new ArrayList<>();

			order.getItemList().forEach(item -> {
				ItemDTO itemDTO = new ItemDTO();
				itemDTO.setName(item.getName());
				itemDTO.setId(String.valueOf(item.getId()));
				itemDTO.setPrice(item.getPrice());

				CategoryDTO ctDto = new CategoryDTO();

				ctDto.setId(String.valueOf(item.getCategory().getId()));
				ctDto.setName(item.getCategory().getName());

				itemDTO.setCategory(ctDto);

				itemDtoList.add(itemDTO);
			});
			orderDTO.setItemList(itemDtoList);
		}
		return orderDTO;
	}

	public static Order constructOrderEntity(OrderDTO orderDto) {
		Order order = new Order();
		if (orderDto.getAmount() > 0) {
			order.setAmount(orderDto.getAmount());
		}

		List<Item> itemList = new ArrayList<>();

		orderDto.getItemList().forEach(itemDTO -> {
			Item item = new Item();

			if (!itemDTO.getName().isBlank()) {
				item.setName(itemDTO.getName());
			}
			if (itemDTO.getPrice() > 0) {
				item.setPrice(itemDTO.getPrice());
			}

			Category category = new Category();
			if (!itemDTO.getCategory().getName().isBlank()) {
				category.setName(itemDTO.getCategory().getName());
			}
			item.setCategory(category);

			itemList.add(item);
		});

		order.setItemList(itemList);
		order.setDate(LocalDate.now());

		return order;
	}
}
