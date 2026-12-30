package com.tripora.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@NoArgsConstructor
//@RequiredArgsConstructor
@Table(name="payments")
@Entity
public class Payment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long paymentId;
	
	@ManyToOne
	@JoinColumn(name="booking_id")
	private Booking booking;
	
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@CreationTimestamp
	private LocalDate createAt;
	
	private Double amount;
	
	@Column(length=25)
	private String currency;
	
	@Column(length=50)
	private String razorPayOrderId;
	
	@Column(length=50)
	private String razorPayPaymentId;
	
	
	
}
