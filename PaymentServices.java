package com.urbanbites.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    public boolean processPayment(double amount) {
        // Simulação: retorna true se valor > 0
        return amount > 0;
    }
}
