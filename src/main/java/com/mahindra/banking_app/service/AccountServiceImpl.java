package com.mahindra.banking_app.service;

import com.mahindra.banking_app.dto.AccountDto;
import com.mahindra.banking_app.entity.Account;
import com.mahindra.banking_app.mapper.AccountMapper;
import com.mahindra.banking_app.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService{

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account acc = AccountMapper.maptoAccount(accountDto);
       Account savedAccount = accountRepository.save(acc);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(long id) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account details not found for this id "+id));
       return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(long id, double amount) {
      Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account details not found for this id "+id));

      double total = account.getBalance() + amount;
      account.setBalance(total);
      accountRepository.save(account);
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto withdraw(long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("InSufficient Balance"));

        if(account.getBalance() > amount){
            double total = account.getBalance() - amount;
            account.setBalance(total);
            accountRepository.save(account);
        }
        else {
            throw new RuntimeException("balance amount is less than withdraw");
        }
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> account = accountRepository.findAll();
        return account.stream().map((acc) -> AccountMapper.mapToAccountDto(acc)).collect(Collectors.toList());
    }
}
