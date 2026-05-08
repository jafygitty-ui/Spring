package p1.p2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {
    @GetMapping("/hello")
	public String Hello() {
	
	
	return "HEllo WOrld";
}
}
