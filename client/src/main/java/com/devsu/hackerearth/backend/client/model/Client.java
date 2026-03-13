package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.Size;

import lombok.Setter;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Client extends Person {

	@Column(name = "password", nullable = false, length = 100)
	@Size(min = 4, max = 100)
	private String password;

	@Column(name = "active", nullable = false)
	private boolean active;
}
