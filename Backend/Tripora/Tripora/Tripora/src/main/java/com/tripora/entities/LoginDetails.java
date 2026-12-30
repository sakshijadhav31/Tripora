package com.tripora.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Entity
@Table(name="login_details")

public class LoginDetails {
	@Column(name="user_id")
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;
	@Column(length = 50,unique = true,nullable = false)
	@NonNull
	private String email;
	@Column(length = 50,nullable = false)
	@NonNull
	private  String name;
	@Enumerated(EnumType.STRING)
	@NonNull
	@Column(nullable = false)
	private Role role;
	@CreationTimestamp
	@Column
	private LocalDate createdAt;
	@UpdateTimestamp
	@Column
	private LocalDate updatedAt;
	@Column(nullable = false,length = 50)
	private String password;
}
