package dowluru.aakash.demo;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PathVariableExample {
    @PostMapping("/dereshi/{name}")
    public String returnValue(@PathVariable String name) {
        return name + " is a good name.";
    }
}
