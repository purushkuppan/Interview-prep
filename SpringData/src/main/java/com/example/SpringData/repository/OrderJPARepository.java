package com.example.SpringData.repository;

import com.example.SpringData.entity.OrderEntity;
import com.example.SpringData.models.CustomerDetailsView;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderJPARepository extends JpaRepository<OrderEntity, Integer> {

    List<OrderEntity> findByCustomerNameLike(String name);

    List<OrderEntity> findByCustomerNameLikeOrderByAddress(String s);

    @Query("SELECT o from OrderEntity o WHERE o.customerName like %:name%")
    List<OrderEntity> searchByCustomerNameLike(String name, Sort sort);

    @Query(name = "OrderEntity.findByCustomerName", nativeQuery = true)
    List<OrderEntity> searchByNative(@Param("name")  String name);

    List<CustomerDetailsView> findAllByItemName(String itemName);
}
