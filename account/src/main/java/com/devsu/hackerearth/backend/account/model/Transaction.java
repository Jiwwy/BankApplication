package com.devsu.hackerearth.backend.account.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.FetchType;

@Getter
@Setter
@NoArgsConstructor 
@Entity
public class Transaction extends Base {

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "date", nullable = false)
	private Date date;

	@Column(name = "type", nullable = false, length = 100)
	@NotNull
	@Size(min = 1, max = 100)
	private String type;

	@Column(name = "amount", nullable = false, precision = 12, scale = 2)
	@NotNull
	@Digits(integer = 12, fraction = 2)
	private double amount;

	@Column(name = "balance", nullable = false, precision = 12, scale = 2)
	@NotNull
	@Digits(integer = 12, fraction = 2)
	private double balance;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "account_id", nullable = false)
	private Account account;

}
