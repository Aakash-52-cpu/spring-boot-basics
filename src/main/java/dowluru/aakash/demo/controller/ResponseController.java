package dowluru.aakash.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import dowluru.aakash.demo.dto.CreateResponseRequest;
import dowluru.aakash.demo.dto.CreateUserRequest;
import dowluru.aakash.demo.service.ResponseProviderService;

@RestController
public class ResponseController {

    private final ResponseProviderService responseProviderService;

    public ResponseController(ResponseProviderService responseProviderService) {
        this.responseProviderService = responseProviderService;
    }
    @PostMapping("/entities")
    public ResponseEntity<CreateResponseRequest> giveResponses(@RequestBody CreateUserRequest createUserRequest) {
        CreateResponseRequest response = responseProviderService.giveResponses(createUserRequest);
        if ("error".equalsIgnoreCase(response.getResult())) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }
}
