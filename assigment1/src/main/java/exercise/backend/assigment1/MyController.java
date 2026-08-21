package exercise.backend.assigment1;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    // Tehtävä 1: /index päätepiste
    @GetMapping("/index")
    public String mainPage() {
        return "This is the main page";
    }

    // Tehtävä 1: /contact päätepiste
    @GetMapping("/contact")
    public String contactPage() {
        return "This is the contact page";
    }

    // Tehtävä 2: /hello päätepiste parametreilla ?location=...&name=...
    @GetMapping("/hello")
    public String welcome(@RequestParam String location, @RequestParam String name) {
        return "Welcome to the " + location + " " + name + "!";
    }
}
