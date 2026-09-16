package no.soprasteria.kaffebar.controller;

import no.soprasteria.kaffebar.api.OrdersApi;
import no.soprasteria.kaffebar.model.Coffee;
import no.soprasteria.kaffebar.model.CoffeeOrder;
import no.soprasteria.kaffebar.model.CoffeeRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;


@RestController
public class OrderController implements OrdersApi {
    private static int orderNr = 0;

    @Override
    public ResponseEntity<CoffeeOrder> getOrder(Integer orderId) {
        if(orderId > orderNr) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found");
        }
        var coffeeOrder = new CoffeeOrder(orderId, CoffeeOrder.StatusEnum.IN_PROGRESS,
                new Coffee(UUID.randomUUID(), "Flat white", 42.5));
        return ResponseEntity.ok(coffeeOrder);
    }

    @Override
    public ResponseEntity<CoffeeOrder> postOrder(CoffeeRequest coffeeRequest) {
        orderNr++;
        var coffeeOrder = new CoffeeOrder(orderNr, CoffeeOrder.StatusEnum.IN_PROGRESS,
                new Coffee(UUID.randomUUID(), "Flat white", 42.5));
        return ResponseEntity.ok(coffeeOrder);
    }
}

