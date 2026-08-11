package dowluru.aakash.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import dowluru.aakash.demo.service.UserService;

@RestController
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/dereshi/{name}")
    public String returnValue(@PathVariable String name) {
        return userService.returnName(name);
    }
}
