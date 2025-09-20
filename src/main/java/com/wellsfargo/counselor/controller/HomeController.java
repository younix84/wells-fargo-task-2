package com.wellsfargo.counselor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

  @GetMapping("/")
  public String root() {
    return "OK";
  }

  @GetMapping("/hello")
  public String hello() {
    return "Hello";
  }
}
