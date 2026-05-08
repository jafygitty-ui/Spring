package com.example.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {
  @GetMapping("/")
	public String ShowHome() {
	  return "home";
  }
  @GetMapping("/info")
  public String ShowPage1()
  {
	  return "page1";
  }
  @GetMapping("/sys")
  public String ShowPage2()
  {
	  return "page2";
  }
}

