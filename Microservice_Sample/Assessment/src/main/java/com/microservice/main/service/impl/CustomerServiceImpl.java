package com.microservice.main.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.main.entity.Customer;
import com.microservice.main.entity.CustomerAccounts;
import com.microservice.main.enums.AccountTypeEnum;
import com.microservice.main.model.AccountRequestModel;
import com.microservice.main.model.ResponseModel;
import com.microservice.main.model.SavingsModel;
import com.microservice.main.repository.CustomerRepository;
import com.microservice.main.service.CustomerService;

import jakarta.persistence.NoResultException;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public ResponseModel getCustomerByNo(String customerNumber) {
        
        Customer customer = customerRepository.findByCustomerNumber(Long.valueOf(customerNumber));
        ResponseModel response = new ResponseModel();
        if(customer != null) {
            response.setCustomerNumber(customer.getCustomerNumber().toString());
            response.setCustomerName(customer.getCustomerName());
            response.setCustomerMobile(customer.getCustomerMobile());
            response.setCustomerEmail(customer.getCustomerEmail());
            response.setAddress1(customer.getAddress1());
            response.setAddress2(customer.getAddress2());

            List<CustomerAccounts> accounts = customer.getSavings();
            List<SavingsModel> savings = new ArrayList<>();
            accounts.stream().forEach(item -> {
                SavingsModel account = new SavingsModel();
                account.setAccountNumber(item.getAccountNo().toString());
                account.setAccountType(item.getAccountType().name());
                account.setAvailableBalance(item.getAvailableBalance().toPlainString());
                savings.add(account);
            });
            response.setSavings(savings);

            response.setTransactionStatusCode("302");
            response.setTransactionStatusDescription("Customer Account Found.");

            return response;
        } else {
            throw new NoResultException("Customer Not Found");
        }
    }

    @Override
    public ResponseModel createCustomerAccount(AccountRequestModel requestModel) {
        Customer customer = new Customer();
        customer.setCustomerName(requestModel.getCustomerName());
        customer.setCustomerMobile(requestModel.getCustomerMobile());
        customer.setCustomerEmail(requestModel.getCustomerEmail());
        customer.setAddress1(requestModel.getAddress1());
        customer.setAddress2(requestModel.getAddress2());
        customer.setSavings(Arrays
                .asList(new CustomerAccounts(null,
                     AccountTypeEnum.fromString(requestModel.getAccountType()), 
                     new BigDecimal(0), 
                     customer)));

        customer = customerRepository.updateOrInsert(customer);

        ResponseModel response = new ResponseModel();
        response.setCustomerNumber(customer.getCustomerNumber().toString());
        response.setTransactionStatusCode("201");
        response.setTransactionStatusDescription("Customer account created");
        
        return response;
    }
    
}
