package com.socialmedia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.socialmedia.model.Balance;
import com.socialmedia.repository.BalanceRepository;
@Service
public class BalanceService {
	@Autowired
	private BalanceRepository balanceRepository;

    public Balance create(Balance balance) {
    	System.out.println(balance.getId());
        return balanceRepository.save(balance);
    }

    public List<Balance> findAllBalances() {
        return balanceRepository.findAll();
    }
    public Balance findBalanceById(Long id) {
        return balanceRepository.findById(id);
    }
    public Balance updateBalance(Long id, Balance balance) {
        return balanceRepository.update(id, balance);
    }

}
	


