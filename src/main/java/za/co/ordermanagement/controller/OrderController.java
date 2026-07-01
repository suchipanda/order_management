package za.co.ordermanagement.controller;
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

import za.co.ordermanagement.dto.ItemDTO;
import za.co.ordermanagement.dto.OrderDTO;
import za.co.ordermanagement.exception.OrderException;
import za.co.ordermanagement.service.OrderService;
import za.co.ordermanagement.service.OrderServiceImpl;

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
		}catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return new ResponseEntity<>("Order created successfully with id: " +orderDto.getId() ,HttpStatus.CREATED );
		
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
		
		return new ResponseEntity<>(orderDTO ,HttpStatus.OK );
	}
	
	@GetMapping("/orderlist")
	public String getOrderList() {
		return "Get all oreders list";
	}
	
	@PutMapping("/order/update/{id}")
	public String updateOrder() {
		return "Order updated by ID";
	}
	
	@DeleteMapping("/order/delete/{id}")
	public String deleteOrderById() {
		return "Order deleted by ID";
	}
	

}
