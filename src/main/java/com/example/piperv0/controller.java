package com.example.piperv0;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jamendo")
public class controller {
 private jamendoservice apiservice;

 public controller(jamendoservice apiservice){
     this.apiservice = apiservice;

 }
 @GetMapping("/tracks")
public ResponseEntity<String> tracks(){
     try{
         return ResponseEntity.ok(apiservice.getTracks());
     }
     catch ( Exception e){
         return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(e.getMessage());
     }
 }
 @GetMapping("/ping")
    public String ping(){
     return "pong";
 }

}
