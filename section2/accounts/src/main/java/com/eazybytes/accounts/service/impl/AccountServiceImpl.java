package com.eazybytes.accounts.service.impl;


import com.eazybytes.accounts.Entity.Accounts;
import com.eazybytes.accounts.Entity.Customer;
import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.exceptions.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exceptions.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountsMapper;
import com.eazybytes.accounts.mapper.Customermapper;
import com.eazybytes.accounts.repository.AccountsRepository;
import com.eazybytes.accounts.repository.CustomerRepository;
import com.eazybytes.accounts.service.IAccountsService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountsService {



    @Autowired
     private AccountsRepository accountsRepository;


     @Autowired
     private CustomerRepository customerRepository;

    /**
     * @param customerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = Customermapper.mapToCustomer(customerDto, new Customer());

        Optional<Customer> byMobileNumber = customerRepository.findByMobileNumber(customerDto.getMobileNumber());

        if(byMobileNumber.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already registered with this Number " + customerDto.getMobileNumber());
        }

//         customer.setCreatedAt(LocalDateTime.now());
//        customer.setCreatedBy("Ananymous");


        Customer savedCustomer = customerRepository.save(customer);
              accountsRepository.save(createNewAccount(savedCustomer));

    }


    private Accounts createNewAccount(Customer customer){
       Accounts newaccounts=new Accounts();
       newaccounts.setCustomerId(customer.getCustomerId());

        Long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newaccounts.setAccountNumber(randomAccNumber);

        newaccounts.setAccountType(AccountsConstants.SAVINGS);

        newaccounts.setBranchAddress(AccountsConstants.ADDRESS);

//        newaccounts.setCreatedAt(LocalDateTime.now());
//        newaccounts.setCreatedBy("Ananympus");

         return  newaccounts;

    }


    /**
     * @param mobileNumber
     * @return Acconts deatils  based on given number
     */
    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
          Customer customer=  customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                  ()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber)
          );

      Accounts accounts= accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString())
        );

        CustomerDto customerDto = Customermapper.mapToCustomerDto(customer, new CustomerDto());

        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts,new AccountsDto()));

        return customerDto;
    }

    /**
     * @param customerDto
     * @return
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();

        if (accountsDto != null) {
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountsDto.getAccountNumber().toString())
            );

        AccountsMapper.mapToAccounts(accountsDto, accounts);
        accountsRepository.save(accounts);


            Long customerId = accounts.getCustomerId();
            var customer = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "CustomerId", customerId.toString())
            );

            Customermapper.mapToCustomer(customerDto,customer);
            customerRepository.save(customer);

            isUpdated=true;

        }
        return isUpdated;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber)
        );

        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());

      return true;
    }

}
