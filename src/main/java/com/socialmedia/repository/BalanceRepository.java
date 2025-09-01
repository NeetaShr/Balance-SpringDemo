package com.socialmedia.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Component;

import com.socialmedia.model.Balance;

@Component
public class BalanceRepository {
	private static HashMap<Long, Balance> balanceMap = new HashMap<>();
	private static Long id = 0L;

	public Balance save(Balance balance) {
		id += 1L;
		System.out.println(balanceMap.get(id));
        balance.setId(id);
        balanceMap.put(id, balance);
        return balance;    
	    }
	
	 public List<Balance> findAll() {
	        return new ArrayList<>(balanceMap.values());
	    }
	
	}

	
