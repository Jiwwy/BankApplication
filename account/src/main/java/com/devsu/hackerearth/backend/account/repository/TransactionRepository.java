package com.devsu.hackerearth.backend.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Recupero en la ultima transaccion para saber el saldo
    Optional<Transaction> findTopByAccount_IdOrderByDateDesc(Long accountId);

    @Query("SELECT new com.devsu.hackerearth.backend.account.model.dto.BankStatementDto(t.date, a.number, a.type, a.initialAmount, a.isActive, t.type, t.amount, t.balance) FROM Transaction t INNER JOIN t.account a WHERE a.clientId = :clientId AND t.date BETWEEN :startDate AND :endDate")
    List<BankStatementDto> getAllByAccountClientIdAndDateBetween(@Param("clientId") Long clientId,
            @Param("startDate") Date startDate, @Param("endDate") Date endDate);

}
