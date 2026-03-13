package com.microservice.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.main.model.AccountRequestModel;
import com.microservice.main.model.ResponseModel;
import com.microservice.main.service.CustomerService;

import jakarta.persistence.NoResultException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    /** 
     * @param customerNo
     * @return ResponseModel
     */
    @GetMapping(value = "/v1/account/{customerNo}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseModel retrieveAccount(@PathVariable String customerNo) {

        ResponseModel response = new ResponseModel();

        try {
            response = customerService.getCustomerByNo(customerNo);
            return response;
        } catch (NoResultException ex) {
            response.setTransactionStatusDescription(ex.getMessage());
            response.setTransactionStatusCode("401");
            return response;
        }
    }

    /** 
     * @param acccountDetails
     * @return ResponseModel
     */
    @PostMapping(value = "/v1/account", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseModel createAccount(@RequestBody @Valid AccountRequestModel acccountDetails, 
        BindingResult bindingResult){
        
        ResponseModel response = new ResponseModel();
        if(bindingResult.hasErrors()){
            String error = bindingResult.getFieldErrors().get(0).getDefaultMessage();

            response.setTransactionStatusDescription(error);
            response.setTransactionStatusCode("400");
        } else {
            response = customerService.createCustomerAccount(acccountDetails);
        }

        return response;
    }


}
