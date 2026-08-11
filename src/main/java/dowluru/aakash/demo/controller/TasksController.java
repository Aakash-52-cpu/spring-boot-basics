package dowluru.aakash.demo.controller;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import dowluru.aakash.demo.dto.CreateUserRequest;
import dowluru.aakash.demo.service.TasksService;

@RestController
// @SpringBootApplication
public class TasksController {
    private final TasksService tasksService;
    public TasksController (TasksService tasksService) {
        this.tasksService = tasksService;
    }
    @PostMapping("/tasks")
    public CreateUserRequest createUser(@RequestBody CreateUserRequest createUserRequest){
        return tasksService.createUser(createUserRequest);
    }

    // public static void main(String[] args) {
    //     SpringApplication.run(PostApiCreationController.class, args);
    // }
}
