package codesquad.codestagram;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class UserController {

    Logger logger = LoggerFactory.getLogger(UserController.class);
    private List<User> users = Collections.synchronizedList(new ArrayList<>());

    @PostMapping("/users")
    public String create(@ModelAttribute User newUser) {
        logger.debug("Create User: {}", newUser);
        users.add(newUser);
        return "redirect:/register-done.html";
    }

    @GetMapping("/users")
    public String list(Model model) {
        logger.debug("List all Users: {}", users.size());
        logger.debug("List all Users: {}", users);
        model.addAttribute("users", users);
        return "userList";
    }

    @PostConstruct
    public void init() {
        users.add(new User("honux", "honux@code.com", "pa55w0rd1"));
        users.add(new User("crong", "crong@code.com", "pa55w0rd2"));
        users.add(new User("jk", "jk@code.com", "pa55w0rd3"));
        logger.info("{} users have been initialized!", users.size());
    }
}
