package com.sp.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sp.main.model.crypto;
import com.sp.main.service.CryptoService;


@RestController
@RequestMapping("/crypto")
public class CryptoController {
	

	private final CryptoService cService;
	
	public CryptoController(CryptoService cs) {
		cService=cs;
	}
	
	@GetMapping("/text")
	public String getTxt() {
		return "Returning the price of Cryptocurrenecies";
	}
	
	@GetMapping("/{name}")
	public crypto getCrypto(@PathVariable String name) {
		double price=cService.getCrptoprice(name);
		
		return new crypto(name, price);
	}
	
}
