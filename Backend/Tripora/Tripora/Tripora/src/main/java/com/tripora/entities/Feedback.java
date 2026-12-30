package com.tripora.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@ToString
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="feedbacks")
@Entity
public class Feedback {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long feedbackId;
	
	@ManyToOne
	@JoinColumn(nullable = false,name="customer_id")
	private Customer customer;
	
	@ManyToOne
	@JoinColumn(nullable=false,name="booking_id")
	private Booking booking;
	
	@ManyToOne
	@JoinColumn(nullable=false,name="package_id")
	private TourPackage tourPackage;
	
	@Column(length=50,nullable=false)
	@NonNull
	private String comment;
	
	@NonNull
	private Integer rating;
	
	@CreationTimestamp
	private LocalDate createdAt;
}
