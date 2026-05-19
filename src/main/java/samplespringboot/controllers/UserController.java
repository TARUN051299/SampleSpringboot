package samplespringboot.controllers;

import com.google.gson.Gson;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import samplespringboot.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {
    Map<String, User> users =new HashMap<>();

    @GetMapping("/spring")
    ResponseEntity<String> sampleSpring(
            @RequestBody String body,
            @RequestParam String param,
            @RequestHeader String id,
            @RequestHeader String user,
            @RequestHeader HttpHeaders headers
    ) {

        System.out.println("Request: " + body);
        System.out.println("Request Param: " + param);
        System.out.println("Request Header ID: " + id);

        System.out.println("Request Header Location: " + headers.get("location").getFirst());
        System.out.println("Request Header Version: " + headers.get("version").getFirst());

        System.out.println("-----------------------------------");

        headers.toSingleValueMap().forEach((key, value) -> System.out.println(key + ": " + value));

        if (!user.equals("userA")) {
            return ResponseEntity.badRequest().body("Enter valid user");
//            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok("Myserver Spring Boot");
    }

    @PostMapping("/Create_user")
    ResponseEntity<User> create(@RequestBody User req) {
       System.out.println(new Gson().toJson(req));
       // System.out.println(req);

        users.put(req.id, req);

        return ResponseEntity.ok(req);
    }
    @GetMapping("/User/{id}")
    ResponseEntity<User>getuser(@PathVariable String id) {
        System.out.println(id);
        return ResponseEntity.ok(users.get(id));
    }
    @GetMapping("/users")
    ResponseEntity<List<User>> getuser() {
        System.out.println("get user data all");
        return ResponseEntity.ok(users.values().stream().toList());
    }

    @PutMapping("/users/{userid}")
    ResponseEntity<User> update(@PathVariable String userid,String UUID,
                                @RequestBody User user
    ) {
        if(users.containsKey(userid)){

            users.put(userid, user);
            System.out.println("user Updated");
            return ResponseEntity.ok(user);
        }else {
            System.out.println("user is not upadted");

            return ResponseEntity.notFound().build();
        }


    }
//    @GetMapping("/hello")
//    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
//        return String.format("Hello %s!", name);
//    }

    @DeleteMapping("/users/{id}")
    ResponseEntity delete(@PathVariable String id){
        if(!users.containsKey(id)){
            System.out.println("userid is not deleted");
            return ResponseEntity.notFound().build();

        }
        users.remove(id);
        System.out.println("userid is deleted ");
        return ResponseEntity.ok().build();
    }
}
