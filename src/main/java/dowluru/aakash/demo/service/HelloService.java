package dowluru.aakash.demo.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String returnSentence() {
        return "<b>Hello.</b><br>My name is Aakash.</br>";
    }
}
