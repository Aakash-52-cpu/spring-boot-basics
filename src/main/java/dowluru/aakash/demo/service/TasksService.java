package dowluru.aakash.demo.service;

import org.springframework.stereotype.Service;

import dowluru.aakash.demo.dto.CreateUserRequest;

@Service
public class TasksService {
    public CreateUserRequest createUser(CreateUserRequest createUserRequest) {
        return createUserRequest;
    }
}
