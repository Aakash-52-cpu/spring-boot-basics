package dowluru.aakash.demo.service;

import org.springframework.stereotype.Service;

import dowluru.aakash.demo.dto.CreateResponseRequest;

@Service
public class AnimeDetailsService {
    public CreateResponseRequest getAnimeDetails(String name, String animeName) {
        CreateResponseRequest response = new CreateResponseRequest();
        if (name.isBlank() || animeName.isBlank()) {
            response.setResult("Error");
            response.setMessage("Data incomplete");
            return response;
        }
        
        response.setResult("Success");
        response.setMessage("Data received successfully. This is " + name + " from " + animeName + ".");
        return response;
    }
}
