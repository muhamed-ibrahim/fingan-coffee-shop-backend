package com.coffee.fingan.shared;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class ApiResponse {

    // success
    public static ResponseEntity<Object> success(String message, Object data, HttpStatus status){
        Map<String,Object> map = new HashMap<>();
        map.put("success",true);
        map.put("message",message);
        map.put("status",status.value());
        if(data!=null){
            map.put("data",data);
        }

        return ResponseEntity.status(status).body(map);
    }

    public static ResponseEntity<Object> error(String message, Object errors,String path , HttpStatus status){
        Map<String,Object> map = new HashMap<>();
        map.put("success",false);
        map.put("message",message);
        map.put("status",status.value());
        if (path!=null){
            map.put("path",path);
        }
        if(errors!=null){
            map.put("errors",errors);
        }
        return ResponseEntity.status(status).body(map);
    }
}
