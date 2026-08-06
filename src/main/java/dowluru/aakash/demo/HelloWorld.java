package dowluru.aakash.demo;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// @SpringBootApplication
@RestController
public class HelloWorld {

	@GetMapping("/zehahaha")
	public String zehahaha() {
		return "<b>Hello.</b><br>My name is Aakash.";
	}
	// public static void main(String[] args) {
	// 	SpringApplication.run(HelloWorld.class, args);
	// }
}
