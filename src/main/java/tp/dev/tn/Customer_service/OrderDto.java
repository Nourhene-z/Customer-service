package tp.dev.tn.Customer_service;

import java.io.Serializable;

public class OrderDto implements Serializable {
    Long customerId;
    String productName;

    public OrderDto() {
    }

    public OrderDto(Long customerId, String productName) {
        this.customerId = customerId;
        this.productName = productName;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getProductName() {
        return productName;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
