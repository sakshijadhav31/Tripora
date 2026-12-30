package com.tripora.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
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
@Table(name="customers")
@Entity
public class Customer  {
	@Id
	private Long customerId;
	@Column(length=50,nullable=false)
	@NonNull
	private String firstName;
	@Column(length=50,nullable=false)
	@NonNull
	private String lastName;
	@Column(length=50,nullable=false,unique=true)
	@NonNull
	private String mobileNo;
	@OneToOne
	@MapsId
	@JoinColumn(name="customer_id")
	private LoginDetails logindetails;
	
}
