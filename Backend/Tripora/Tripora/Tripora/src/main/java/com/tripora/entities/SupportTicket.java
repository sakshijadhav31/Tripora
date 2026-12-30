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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@ToString
@NoArgsConstructor
//@RequiredArgsConstructor
@Table(name="support_ticket")
@Entity
public class SupportTicket {

  @Id
  @Column
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long spTicketID;

  @Column(length=50)
  @NonNull
 private String description;
  @Column(length=50)
  @NonNull
 private  String subject;
  
  @Enumerated(EnumType.STRING)
 private Priority priority;
  
  
  @Enumerated(EnumType.STRING)
  private Status status;
  
  
  private String adminResponse;
  
  @CreationTimestamp
  private LocalDate createdAt;
  
  @Column
  private LocalDate resolvedAt;
  @OneToOne
  @JoinColumn(name="customer_id")
  private Customer costomerId;
  
  @OneToOne
  @JoinColumn(name="booking_id")
  private Booking bookingId;
	
}
