package com.tripora.entities;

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
@Table(name="guides")
@Entity
public class Guide {

	@Column(nullable=false,length = 50)
	@NonNull
	private String firstName;
	
	@Column(nullable=false,length = 50)
	@NonNull
	private String lastName;
	
	@Column(nullable=false,length = 50)
	@NonNull
	private String specialization;
	
	@Column(nullable=false)
	private Long experienceInYears;
	
	@Column(nullable=false,unique = true,length=50)
	private String mobileNo;
	
	@MapsId
	@OneToOne
	@Id
	@JoinColumn(name="guide_id")
	private LoginDetails loginDetails;
	
}
