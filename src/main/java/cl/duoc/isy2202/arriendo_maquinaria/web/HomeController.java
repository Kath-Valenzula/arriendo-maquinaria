package cl.duoc.isy2202.arriendo_maquinaria.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import cl.duoc.isy2202.arriendo_maquinaria.data.EquipoData;

@Controller
public class HomeController {

  @GetMapping("/")
  public String home(Model model) {
    model.addAttribute("equipos", EquipoData.findAll());
    return "index";
  }

  @GetMapping("/recetas")
  public String compat() {
    return "redirect:/equipos";
  }
}