package com.example.springboot3_1_3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
  
  @GetMapping( "/hello" )
  public String sayHello() {
    return "Hello, world!";
  }
 
  @GetMapping( "/hello2" )
  public String sayHello( @RequestParam( "name" ) String name ) {
    return "Hello, world! こんにちは" + name + "さん!";
  }
  
  @GetMapping( "/hello3" )
  public String sayHello( int age, String name ) {
    return name + "さんは" + age + "歳です。";
  }
  
  @GetMapping( "/hello3/{name}" )
  public String sayHello2( @PathVariable( "name" ) String name ) {
    return "Hello, world! こんにちは" + name + "さん!";
  }
  
  @PostMapping( "/hello4" )
  public String sayHello3( @RequestParam( "name" ) String name ) {
    return "Hello, world! こんにちは" + name + "さん!";
  }

}
