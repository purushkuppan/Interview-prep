package com.example.SpringData;

import com.example.SpringData.entity.OrderEntity;
import com.example.SpringData.repository.OrderJPARepository;
import com.example.SpringData.repository.OrderRepository;
import jakarta.persistence.NamedNativeQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Component
@Profile("jpa")
@Transactional
public class JPACommandLineRunner implements CommandLineRunner {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderJPARepository orderJPARepository;

    @Override
    public void run(String... args) throws Exception {
       // orderRepository.getAllValue();
       // orderRepository.insertAndGetValue();

        orderJPARepository.deleteAll();

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setOrderId(13);
        orderEntity.setItemName("item1");
        orderEntity.setCustomerName("test");
        orderEntity.setAddress("address");

        System.out.println("inserting from jpa repository");
        orderJPARepository.save(orderEntity);

        List<OrderEntity> all = orderJPARepository.findAll();
        System.out.println("all from jpa repository "+ all);

        orderEntity.setAddress("address2 dflkajskdl");

        orderJPARepository.save(orderEntity);
        System.out.println("last updated from jpa repository "+ orderJPARepository.findById(13).orElse(null));

        orderJPARepository.deleteById(13);

        orderJPARepository.deleteAll();

        List<OrderEntity> all2 = new ArrayList<>();
        IntStream.range(10, 20).forEach(i -> {
            OrderEntity orderEntity2 = new OrderEntity();
            orderEntity2.setOrderId(i);
            orderEntity2.setItemName("item2"+i);
            orderEntity2.setCustomerName("test2"+i);
            orderEntity2.setAddress("address2"+i);
            all2.add(orderEntity2);
        });

        orderJPARepository.saveAll(all2);

        List<OrderEntity> all3 = orderJPARepository.findAll();
        System.out.println("all from jpa repository "+ all3);

        System.out.println("find by customer Name "+ orderJPARepository.findByCustomerNameLikeOrderByAddress("tes%"));

        System.out.println("Custom query JPQL Name "+ orderJPARepository.searchByCustomerNameLike("test%", Sort.by("itemName")));

        System.out.println("Native query JPQL Name "+ orderJPARepository.searchByNative("test20"));

        System.out.println("Projections --> "+ orderJPARepository.findAllByItemName("item20"));

        executePagination();

    }

    private void executePagination() {

        System.out.println("executing pagination");

        Page<OrderEntity> page = orderJPARepository.findAll(Pageable.ofSize(2));

        System.out.println("page size "+ page.getSize());
        System.out.println("page number "+ page.getTotalPages());
        System.out.println("page total "+ page.getTotalElements());
        System.out.println("page Current page "+ page.getNumber());

        page =  orderJPARepository.findAll(page.getPageable().next());

        System.out.println("page size "+ page.getSize());
        System.out.println("page number "+ page.getTotalPages());
        System.out.println("page total "+ page.getTotalElements());
        System.out.println("page Current page "+ page.getNumber());

        page =  orderJPARepository.findAll(page.getPageable().previousOrFirst());

        System.out.println("page size "+ page.getSize());
        System.out.println("page number "+ page.getTotalPages());
        System.out.println("page total "+ page.getTotalElements());
        System.out.println("page Current page "+ page.getNumber());
    }
}
