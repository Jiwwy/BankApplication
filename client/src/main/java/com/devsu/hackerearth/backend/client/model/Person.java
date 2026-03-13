package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@Table(name = "person", uniqueConstraints = { @UniqueConstraint(columnNames = { "dni" }) })
public class Person extends Base {

	@Column(name = "name", nullable = false, length = 300)
	@NotNull
	@Size(min = 1, max = 300)
	private String name;

	@Column(name = "dni", nullable = false, length = 100)
	@NotNull
	@Size(min = 1, max = 100)
	private String dni;

	@Column(name = "gender", nullable = false)
	@NotNull
	private String gender;

	@Column(name = "age", nullable = false)
	@Min(value = 0)
	private int age;

	@Column(name = "address", nullable = false, length = 200)
	@Size(min = 10, max = 200)
	private String address;

	@Column(name = "phone", nullable = true, length = 20)
	@Size(max = 20)
	private String phone;
}
