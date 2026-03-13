package com.microservice.main.service;

import com.microservice.main.model.AccountRequestModel;
import com.microservice.main.model.ResponseModel;

public interface CustomerService {

    public ResponseModel getCustomerByNo(String customerNumber);

    public ResponseModel createCustomerAccount(AccountRequestModel requestModel);

}
