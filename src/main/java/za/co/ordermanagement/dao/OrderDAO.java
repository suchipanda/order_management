package za.co.ordermanagement.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import za.co.ordermanagement.dao.entity.Order;

@Repository
public interface OrderDAO extends JpaRepository<Order, Long> {

}
