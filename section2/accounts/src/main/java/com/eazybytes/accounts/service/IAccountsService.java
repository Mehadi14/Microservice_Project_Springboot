package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;
import org.springframework.stereotype.Service;

@Service
public interface IAccountsService {

    /**
     *
     * @param customerDto
     */
    void  createAccount(CustomerDto customerDto);

    /**
     *
      * @param mobileNumber
     * @return
     */


    CustomerDto fetchAccount(String mobileNumber);


    boolean updateAccount(CustomerDto customerDto);



    boolean deleteAccount(String mobileNumber);



}
