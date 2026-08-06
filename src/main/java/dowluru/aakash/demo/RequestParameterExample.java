package dowluru.aakash.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class RequestParameterExample {
    @PostMapping("/details")
    public ResponseEntity<CreateResponseRequest> getAnimeDetails(@RequestParam String name, @RequestParam String animeName) {
        CreateResponseRequest createResponseRequest = new CreateResponseRequest();
        if (name.isBlank() || animeName.isBlank()) {
            createResponseRequest.setResult("Error");
            createResponseRequest.setMessage("Data incomplete");
            return ResponseEntity.badRequest().body(createResponseRequest);
        }
        
        createResponseRequest.setResult("Success");
        createResponseRequest.setMessage("Data received successfully. This is " + name + " from " + animeName + ".");
        return ResponseEntity.ok(createResponseRequest);
    }
}
