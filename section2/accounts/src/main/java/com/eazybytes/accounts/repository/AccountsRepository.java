package com.eazybytes.accounts.repository;

import com.eazybytes.accounts.Entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts,Long> {

     @Override
     Optional<Accounts> findById(Long aLong);

     Optional<Accounts> findByCustomerId(Long mobileNumber);


     @Transactional //  so, plz execute the query of this method  inside a Transaction... spring data JPA run the query inside the transactional
     // if the some errror happens at the run time ,any partial change of the data that is resulted due to the queries will be  rolled back  cz
     //the entire transcation will be rollback by the spring data JPA AND WE ARE in safe hands.
     @Modifying // will tell to the spring  data JpA framework that  these methods is goiing  to modify the data .
     void deleteByCustomerId(Long customerId);
}
