package t2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;

public class UserService {
    private final Set<String> users=new HashSet<>();
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    public void register(String username,String password) {
        if(users.contains(username)){
            log.error("Registration failed : user '{}' already exists", username);
            return;
        }
        if(password==null || password.length()<8){
            log.warn("Password is weak for user '{}'", username);
        }
        users.add(username);
        log.info("User '{}' registered successfully", username);
    }

    static void main() {
        UserService us=new UserService();
        us.register("admin","admin");//base and weak password
        us.register("admin","admin123");//exists
        us.register("Amil","12345678AAA");//successful
        us.register("hacker","12345");//weak password
    }
}
