package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NetBanking2 {

	@GetMapping("bank/deposite/{accountNum}/{amount}/{name}")
	String deposite(@PathVariable int accountNum,@PathVariable int amount,@PathVariable String name,@PathVariable String signature)
	{
		return "The Amount has been Deposite"+10000;
		
	}
	
	 @GetMapping("bank/withdrawal/{name}/{acNo}/{amount}/{mobileNum}")  
	String withdrawal(@PathVariable String name,@PathVariable int acNo,@PathVariable int amount,@PathVariable int mobileNum)
	{
	
		 return "the withdrawal has 20000"; 
	}
	 
	 @GetMapping("bank/checkBalance/{accountNum}/{pin}" )
	 String checkBalance(@PathVariable int accountNum,@PathVariable int pin)
	 {
		 return "Your Balance is " + 500000;
				  
	 }
	 
}
