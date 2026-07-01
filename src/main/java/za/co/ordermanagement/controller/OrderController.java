package za.co.ordermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import za.co.ordermanagement.exception.OrderException;
import za.co.ordermanagement.service.OrderService;
import za.co.ordermanagement.service.OrderServiceImpl;
import za.co.ordermanagement.service.dto.ItemDTO;
import za.co.ordermanagement.service.dto.OrderDTO;

@RestController
@RequestMapping("/api")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping("/order/create")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<String> createOrder(@RequestBody OrderDTO orderDto) {
		try {
			orderDto = orderService.createOrder(orderDto);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return new ResponseEntity<>("Order created successfully with id: " + orderDto.getId(), HttpStatus.CREATED);

	}

	@GetMapping("/order/retrive/{id}")
	public ResponseEntity<OrderDTO> getOrderById(@PathVariable long id) {
		OrderDTO orderDTO = null;

		try {
			orderDTO = orderService.getOrderById(id);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return new ResponseEntity<>(orderDTO, HttpStatus.OK);
	}

	@GetMapping("/orderlist")
	public ResponseEntity<List<OrderDTO>> getOrderList() {
		List<OrderDTO> orderDtoList = null;
		try {
			orderDtoList = orderService.getOrderList();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return new ResponseEntity<>(orderDtoList, HttpStatus.OK);
	}

	@PutMapping("/order/update/{id}")
	public ResponseEntity<String> updateOrderById(@PathVariable long id, @RequestBody OrderDTO orderDTO) {
		try {
			orderService.updateOrderById(id, orderDTO);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return new ResponseEntity<>("Order updated successfully by id: " + id, HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/order/delete/{id}")
	public ResponseEntity<String> deleteOrderById(@PathVariable long id) {
		orderService.deleteOrderById(id);
		return new ResponseEntity<>("Order deleted successfully by id: " + id, HttpStatus.OK);
	}

}
