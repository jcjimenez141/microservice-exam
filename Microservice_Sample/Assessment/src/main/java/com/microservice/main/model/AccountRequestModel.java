package com.microservice.main.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AccountRequestModel {

    @NotBlank(message = "Customer Name is a required field.")
    private String customerName;

    @NotBlank(message = "Customer Mobile is a required field.")
    private String customerMobile;

    @NotBlank(message = "Customer Email is a required field.")
    @Email(message = "Wrong Email Format.")
    private String customerEmail;

    @NotBlank(message = "Address 1 is a required field.")
    private String address1;

    private String address2;
    
    @NotBlank(message = "Account Type is a required field.")
    private String accountType;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return "AccountRequestModel [customerName=" + customerName + ", customerMobile=" + customerMobile
                + ", customerEmail=" + customerEmail + ", address1=" + address1 + ", address2=" + address2
                + ", accountType=" + accountType + "]";
    }

}
