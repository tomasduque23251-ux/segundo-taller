package com.ces2.clase1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ViewController {

    @GetMapping("/resultado")
    public String mostrarResultado(@RequestParam(name = "texto", defaultValue = "Sin resultado") String texto,
                                   Model model) {
        model.addAttribute("resultado", texto);
        return "resultado";
    }
}
