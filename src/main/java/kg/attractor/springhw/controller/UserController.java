package kg.attractor.springhw.controller;


import com.sun.net.httpserver.HttpExchange;
import kg.attractor.springhw.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("users")
public class UserController {
    @PostMapping
    public HttpStatus register(User user, String accountType){
        return HttpStatus.OK;
    }
}
