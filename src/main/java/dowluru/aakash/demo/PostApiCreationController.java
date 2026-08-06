package dowluru.aakash.demo;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
// @SpringBootApplication
public class PostApiCreationController {
    @PostMapping("/tasks")
    public CreateUserRequest createUser(@RequestBody CreateUserRequest createUserRequest){
        return createUserRequest;
    }

    // public static void main(String[] args) {
    //     SpringApplication.run(PostApiCreationController.class, args);
    // }
}
