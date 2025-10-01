package com.example.service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.example.Enum.PaymentStatus;
import com.example.Enum.PaymentType;
public interface PaymentDTO {

	Long userId = null;
	Long planId = null;
	BigDecimal amount = null;
	String currency = null;
	PaymentType paymentType = null;
	PaymentStatus paymentStatus = null;
	LocalDateTime paymentDate = null;
	String transactionId = null;
	Long id = null;

}
