package com.devsu.hackerearth.backend.account.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.UniqueConstraint;
import javax.persistence.Table;
import javax.persistence.OneToMany;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "account", uniqueConstraints =  { @UniqueConstraint(columnNames = {"number"})})
public class Account extends Base {

    @Column(name = "number", nullable = false, length = 300)
    @NotNull
    @Size(min = 1, max = 300)
    private String number;

    @Column(name = "type", nullable = false, length = 100)
    @NotNull
    @Size(min = 1, max = 100)
    private String type;

    @Column(name = "initial_amount", nullable = false, precision = 12, scale = 2)
    @NotNull
    @Digits(integer = 12, fraction = 2)
    private Double initialAmount;

    @Column(name = "active", nullable = false)
    private boolean isActive;

    @Column(name = "client_id", nullable = false)
    @NotNull
    private Long clientId;

    @OneToMany(mappedBy = "account")
    private List<Transaction> transactions;
}
