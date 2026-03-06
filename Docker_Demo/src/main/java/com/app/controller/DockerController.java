package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DockerController {

	@GetMapping("get")
	public void  get() {
		System.out.print("Hello From Docker");
		
	}
}
