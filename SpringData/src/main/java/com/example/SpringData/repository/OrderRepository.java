package com.example.SpringData.repository;

import com.example.SpringData.entity.OrderEntity;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderRepository {

    @Autowired
    private EntityManager entityManager;

    public void getAllValue(){
        List<OrderEntity> orderEntities = entityManager.createQuery("from OrderEntity",  OrderEntity.class)
                .getResultList();
        System.out.println("orderEntities = " + orderEntities);
    }

    public void insertAndGetValue() {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setOrderId(11);
        orderEntity.setItemName("item1");
        orderEntity.setCustomerName("test");
        orderEntity.setAddress("address");

        entityManager.persist(orderEntity);

        OrderEntity orderEntity2 = entityManager.find(OrderEntity.class,11);

        System.out.println("orderEntity = " + orderEntity2);
    }
}
