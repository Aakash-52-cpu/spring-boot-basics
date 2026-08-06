package dowluru.aakash.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResponseEntities {
    @PostMapping("/entities")
    public ResponseEntity<CreateResponseRequest> giveResponses(@RequestBody CreateUserRequest createUserRequest) {
        CreateResponseRequest createResponseRequest = new CreateResponseRequest();
        if (createUserRequest.getName() == null || createUserRequest.getAnimeName() == null || createUserRequest.getName().isEmpty() || createUserRequest.getAnimeName().isEmpty()) {
            createResponseRequest.setResult("Error");
            createResponseRequest.setMessage("Data insufficient");
            return ResponseEntity.badRequest().body(createResponseRequest);
        }
        
        createResponseRequest.setResult("Success");
        createResponseRequest.setMessage("Response returned successfully.");
        return ResponseEntity.ok().body(createResponseRequest);
    }
}
