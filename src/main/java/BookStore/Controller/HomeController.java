package BookStore.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
	
    @GetMapping("/")
    public String home() {
        return "login"; // login.jsp
    }
    
    @RequestMapping("/addBookJsp")
    public String addJsp() {
    	return "addBook";
    }
    
    @RequestMapping("/register")
    public String register() {
    	return "registerUser";
    }
    
    @RequestMapping("/home")
    public String homE() {
    	return "home";
    }
    
    @RequestMapping("/editBook")
    public String editbooks(@RequestParam("id")int id, Model model) {
    	model.addAttribute("id", id);
    	return "updateBooks";
    }
}