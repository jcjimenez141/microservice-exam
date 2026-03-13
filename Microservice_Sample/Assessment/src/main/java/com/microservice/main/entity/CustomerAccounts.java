package com.microservice.main.entity;

import java.math.BigDecimal;

import com.microservice.main.enums.AccountTypeEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@EqualsAndHashCode
@Table(name = "T_CUSTOMER_ACCOUNTS")
public class CustomerAccounts {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ACCOUNT_NO", nullable = false)
    private Long accountNo;

    @Column(name="ACCOUNT_TYPE", nullable = false)
    @Enumerated(EnumType.STRING)
    private AccountTypeEnum accountType;

    @Column(name="AVAILABLE_BALANCE", nullable = false)
    private BigDecimal availableBalance;

    @ManyToOne
    @JoinColumn(name="CUSTOMER_NO", nullable = false, referencedColumnName = "CUSTOMER_NO")
    private Customer account;
}
