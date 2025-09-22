package com.micro.userservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tp")
public class TpController {

	@GetMapping("/getTp")
	public String getTp() {
		return "TP";
	}
	
}
