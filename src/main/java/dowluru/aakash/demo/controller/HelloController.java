package dowluru.aakash.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dowluru.aakash.demo.service.HelloService;

@RestController
public class HelloController {
	private final HelloService helloService;
	public HelloController(HelloService helloService) {
		this.helloService = helloService;
	}
	@GetMapping("/zehahaha")
	public String zehahaha() {
		return helloService.returnSentence();
	}
}
