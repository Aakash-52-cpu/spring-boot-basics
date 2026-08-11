package dowluru.aakash.demo.service;

import org.springframework.stereotype.Service;

import dowluru.aakash.demo.dto.CreateResponseRequest;
import dowluru.aakash.demo.dto.CreateUserRequest;

@Service
public class ResponseProviderService {
    public CreateResponseRequest giveResponses(CreateUserRequest createUserRequest) {
        CreateResponseRequest createResponseRequest = new CreateResponseRequest();
        String name = createUserRequest.getName();
        String animeName = createUserRequest.getAnimeName();
        if (name == null || animeName == null || name.isBlank() || animeName.isBlank()) {
            createResponseRequest.setResult("Error");
            createResponseRequest.setMessage("Data insufficient");
            return createResponseRequest;
        }
        
        createResponseRequest.setResult("Success");
        createResponseRequest.setMessage("Response returned successfully.");
        return createResponseRequest;
    }
}
