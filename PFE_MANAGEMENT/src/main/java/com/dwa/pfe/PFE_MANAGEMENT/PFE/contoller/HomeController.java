package com.dwa.pfe.PFE_MANAGEMENT.PFE.contoller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {

	 @GetMapping("/")
	    public String home() {
	        return "home";
	    }
}
