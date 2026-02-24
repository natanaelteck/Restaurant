package com.urbanbites.controller;

import com.urbanbites.model.CartItem;
import com.urbanbites.model.Order;
import com.urbanbites.repository.OrderRepository;
import com.urbanbites.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/checkout")
    public String checkout(@RequestBody List<CartItem> items, @RequestParam String username){
        double total = items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
        boolean paid = paymentService.processPayment(total);

        Order order = new Order();
        order.setItems(items);
        order.setTotal(total);
        order.setUsername(username);
        order.setPaid(paid);
        orderRepo.save(order);

        if(paid){
            return "✅ Pagamento aprovado! Pedido gerado. Enviar WhatsApp: " +
                    "https://api.whatsapp.com/send?phone=5511999999999&text=Olá, fiz o pedido no Urban Bites!";
        }
        return "❌ Falha no pagamento!";
    }
}
