package com.mahindra.banking_app.controller;

import com.mahindra.banking_app.dto.AccountDto;
import com.mahindra.banking_app.entity.Account;
import com.mahindra.banking_app.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto account){
         AccountDto saveAccount =  accountService.createAccount(account);
         return new ResponseEntity<>(saveAccount,HttpStatus.CREATED);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable long id){
        AccountDto getAccount = accountService.getAccountById(id);
        return ResponseEntity.ok(getAccount);
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable long id , @RequestBody Map<String, Double> request){
        Double amount = request.get("amount");
        AccountDto accountDto = accountService.deposit(id,amount);
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable long id, @RequestBody Map<String,Double> request){
       double amount = request.get("amount");
      AccountDto accountDto = accountService.withdraw(id,amount);
      return ResponseEntity.ok(accountDto);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
       List<AccountDto> accountDto = accountService.getAllAccounts();
       return ResponseEntity.ok(accountDto);
    }

}

