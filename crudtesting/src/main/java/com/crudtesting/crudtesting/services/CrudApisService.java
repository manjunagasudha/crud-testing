package com.crudtesting.crudtesting.services;

import org.springframework.stereotype.Service;
import java.util.HashMap;

import java.util.Map;

@Service
    public class CrudApisService {

        public Map<String, Object> retrieveUser(String email) {
            Map<String, Object> responseJson = new HashMap<>();
            responseJson.put("message", "Successfully retrieved");
            responseJson.put("email", email);
            return responseJson;
        }

        public Map<String, Object> registerUser(String name, String email) {
            Map<String, Object> responseJson = new HashMap<>();
            responseJson.put("name", name);
            responseJson.put("email", email);
            responseJson.put("message", "Successfully registered");
            return responseJson;
        }

        public Map<String, Object> updateUser(String name, String email) {
            Map<String, Object> responseJson = new HashMap<>();
            responseJson.put("name", name);
            responseJson.put("email", email);
            responseJson.put("message", "Successfully updated");
            return responseJson;
        }
    }
