package za.co.ordermanagement.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import za.co.ordermanagement.entity.Order;

@Repository
public interface OrderDAO extends JpaRepository<Order, Long> {

}
