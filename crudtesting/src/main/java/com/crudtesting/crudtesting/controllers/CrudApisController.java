package com.crudtesting.crudtesting.controllers;

import com.crudtesting.crudtesting.services.CrudApisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CrudApisController {
    @Autowired
    private CrudApisService crudApisService;

    @GetMapping("/get-testing")
    public Map<String, Object> getApiTesting() {
        Map<String, Object> responseJson = new HashMap<>();
        responseJson.put("message", "Hello World!!!");
        responseJson.put("status", "Successful");
        return responseJson;
    }

    @GetMapping("/retrieve-user")
    public Map<String, Object> retrieveUser(@RequestParam("email") String email) {
        Map<String, Object> responseJson = crudApisService.retrieveUser(email);
        return responseJson;
    }

    @PostMapping("/register-user")
    public Map<String, Object> registerUser(@RequestBody Map<String, Object> requestJson) {
        String name = requestJson.get("name").toString();
        String email = requestJson.get("email").toString();
        Map<String, Object> responseJson = crudApisService.registerUser(name, email);
        return responseJson;
    }

    @DeleteMapping("/delete-testing")
    public String deleteApiTesting(@RequestParam("userId") Long userId) {
        return "Successfully deleted userId: " + userId;
    }

    @PutMapping("/update-user")
    public Map<String, Object> updateUser(@RequestBody Map<String, Object> requestJson) {
        String email = requestJson.get("email").toString();
        String name = requestJson.get("name").toString();
        Map<String, Object> responseJson = crudApisService.updateUser(name, email);
        return responseJson;
    }
}
