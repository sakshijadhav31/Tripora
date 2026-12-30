package com.tripora.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name="tour_packages")
@Entity
public class TourPackage {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tourId;
	@Column(length=50,nullable=false)
	@NonNull
	private String destination;
	@Column(length=50,nullable=false)
	@NonNull
	private String name;
	@Column
	@CreationTimestamp
	private LocalDate startDate;
	@Column
	@UpdateTimestamp
	private LocalDate endDate;
	@ManyToOne
	@JoinColumn(name="guide")
	private Guide guide;
}
