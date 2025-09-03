package com.socialmedia.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.socialmedia.model.Balance;
import com.socialmedia.service.BalanceService;

@RestController
@RequestMapping("/balance")
public class BalanceController {
	@Autowired
	private BalanceService balanceService;

    @PostMapping
    public Balance createBalance(@RequestBody Balance balanceRequest) {
        return balanceService.create(balanceRequest);
    }

    @org.springframework.web.bind.annotation.GetMapping
    public List<Balance> getAllBalances() {
        return balanceService.findAllBalances();
    }
    
    //@PathVariable long id extracts id from URL and pass it to method.
        @GetMapping("/{id}")
        public Balance getBalance(@PathVariable("id")Long id) {
            return balanceService.findBalanceById(id);
        }


    @PutMapping("/{id}")
    public Balance updateBalance(@PathVariable("id") Long id, @RequestBody Balance balanceRequest) {
        return balanceService.updateBalance(id, balanceRequest);
    }

}
