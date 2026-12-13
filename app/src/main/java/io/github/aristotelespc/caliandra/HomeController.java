package io.github.aristotelespc.caliandra;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("mensagem", "Caliandra em sua fundação.");
        return "index";
    }
}
