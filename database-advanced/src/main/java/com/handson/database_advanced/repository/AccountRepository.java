package com.handson.database_advanced.repository;

import com.handson.database_advanced.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {

    // Derived Query 
    List<Account> findByOwnerName(String ownerName);

    // Derived Query — balance  filter
    List<Account> findByBalanceGreaterThan(Double amount);

    // Custom JPQL Query — range 
    @Query("SELECT a FROM Account a WHERE a.balance BETWEEN :min AND :max")
    List<Account> findByBalanceRange(
        @Param("min") Double min,
        @Param("max") Double max
    );

    // Bulk update — @Modifying 
    @Modifying
    @Query("UPDATE Account a SET a.balance = a.balance + :amount WHERE a.accountNo = :accNo")
    int addToBalance(
        @Param("accNo") String accNo,
        @Param("amount") Double amount
    );

    // Stored Procedure call
    @Query(value = "CALL transfer_money(:sender, :receiver, :amount)", 
           nativeQuery = true)
    void callTransferProcedure(
        @Param("sender") String sender,
        @Param("receiver") String receiver,
        @Param("amount") Double amount
    );
}