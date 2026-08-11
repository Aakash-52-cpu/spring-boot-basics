package dowluru.aakash.demo.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String returnName(String name) {
        String sentence = "My name is ";
        return sentence + name;
    }
}
