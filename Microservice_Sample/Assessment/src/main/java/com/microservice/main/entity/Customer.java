package com.microservice.main.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name = "T_CUSTOMERS")
public class Customer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="CUSTOMER_NO", nullable = false)
    private Long customerNumber;

    @Column(name="CUSTOMER_NAME", nullable = false, length = 50)
    private String customerName;

    @Column(name="CUSTOMER_MOBILE", nullable = false, length = 20)
    private String customerMobile;

    @Column(name="CUSTOMER_EMAIL", nullable = false, length = 50)
    private String customerEmail;

    @Column(name="ADDRESS1", nullable = false, length = 100)
    private String address1;

    @Column(name="ADDRESS2", nullable = true, length = 100)
    private String address2;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<CustomerAccounts> savings;
}
