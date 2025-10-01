package com.example.service;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.entity.Payment;
import com.example.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired 
    private PaymentRepository paymentRepository;

    public PaymentDTO makePayment(PaymentDTO dto) {
        Payment pay = new Payment();
        pay.setId(((Payment) dto).getId());
        pay.setUserId(((Payment) dto).getUserId());
        pay.setPlanId(((Payment) dto).getPlanId());
        pay.setAmount(((Payment) dto).getAmount());
        pay.setCurrency(((Payment) dto).getCurrency());
        pay.setPaymentType(((Payment) dto).getPaymentType());
        pay.setPaymentStatus(((Payment) dto).getPaymentStatus());
        pay.setPaymentDate(((Payment) dto).getPaymentDate());
        pay.setTransactionId(((Payment) dto).getTransactionId());

        Payment saved = paymentRepository.save(pay);

        ((Payment) dto).setId(saved.getId());
        ((Payment) dto).setPaymentDate(saved.getPaymentDate());
        ((Payment) dto).setPaymentStatus(saved.getPaymentStatus());

        return dto;
    }

  
}
