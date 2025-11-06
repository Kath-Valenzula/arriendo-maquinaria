package cl.duoc.isy2202.arriendo_maquinaria.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cl.duoc.isy2202.arriendo_maquinaria.data.EquipoData;
import cl.duoc.isy2202.arriendo_maquinaria.domain.Equipo;

@Controller
@RequestMapping("/equipos")
public class EquipoController {

  @GetMapping
  public String list(
      @RequestParam(required = false) String nombre,
      @RequestParam(required = false) String categoria,
      @RequestParam(required = false) String ubicacion,
      @RequestParam(required = false) Double precioMax,
      Model model) {
    List<Equipo> resultados = EquipoData.search(
        emptyToNull(nombre),
        emptyToNull(categoria),
        emptyToNull(ubicacion),
        precioMax
    );
    model.addAttribute("equipos", resultados);
    return "equipos";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model) {
    Equipo equipo = EquipoData.findById(id).orElse(null);
    model.addAttribute("equipo", equipo);
    return "detalle";
  }

  private String emptyToNull(String s) {
    return (s == null || s.isBlank()) ? null : s;
  }
}