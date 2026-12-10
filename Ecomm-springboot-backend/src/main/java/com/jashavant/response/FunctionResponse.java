package com.jashavant.response;

import com.jashavant.dto.OrderHistory;
import com.jashavant.model.Cart;
import com.jashavant.model.Product;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FunctionResponse {
    private String functionName;
    private Cart userCart;
    private OrderHistory orderHistory;
    private Product product;
}
