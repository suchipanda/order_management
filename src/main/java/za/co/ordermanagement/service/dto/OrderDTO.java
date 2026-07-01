package za.co.ordermanagement.service.dto;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import za.co.ordermanagement.dao.entity.Item;

public class OrderDTO {
	private String id;
	private List<ItemDTO> itemList;
	private double amount;
	private LocalDate date;

	public List<ItemDTO> getItemList() {
		return itemList;
	}

	public void setItemList(List<ItemDTO> itemList) {
		this.itemList = itemList;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	
	

}
