package org.example.kafkademo.controller.def;

import org.example.kafkademo.dto.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("app/account/v1")
public interface IAccount {
    @GetMapping("/get/{accountNumber}")
    ResponseEntity getAccount(@PathVariable("accountNumber") Integer accountNumber);

    @PostMapping("/create")
    ResponseEntity createAccount(@RequestBody Account account);

    @PutMapping("/update")
    ResponseEntity updateAccount(@RequestBody Account account);

    @PutMapping("/delete/{accountNumber}")
    ResponseEntity deleteAccount(@PathVariable("accountNumber") Integer accountNumber);
}
