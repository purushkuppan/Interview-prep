package com.example.SpringData.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ORDER_DETAILS")
@NamedNativeQuery(
        name = "OrderEntity.findByCustomerName",
        query = "SELECT * FROM ORDER_DETAILS WHERE customer_name = :name",
        resultClass = OrderEntity.class
)
public class OrderEntity {

    @Id
    @Column(name = "order_id")
    int orderId;

    @Column(name = "item_name")
    String itemName;

    @Column(name = "customer_name")
    String customerName;

    @Column(name = "address")
    String address;

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "OrderEntity{" +
                "orderId=" + orderId +
                ", itemName='" + itemName + '\'' +
                ", customerName='" + customerName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
