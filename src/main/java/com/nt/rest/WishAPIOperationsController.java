package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wishapi")
public class WishAPIOperationsController {
      @GetMapping("/message")
      public ResponseEntity<String> showWishMessage()
      {
    	  return new ResponseEntity<String>("Good Morning Bhushan",HttpStatus.OK);
      }
}
