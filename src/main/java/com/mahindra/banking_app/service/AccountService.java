package com.mahindra.banking_app.service;

import com.mahindra.banking_app.dto.AccountDto;
import com.mahindra.banking_app.entity.Account;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService {

   AccountDto createAccount(AccountDto account);

   AccountDto getAccountById(long id);

   AccountDto deposit(long id , double amount);

   AccountDto withdraw (long id, double amount);

   List<AccountDto> getAllAccounts();
}
