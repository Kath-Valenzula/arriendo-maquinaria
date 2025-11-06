package cl.duoc.isy2202.arriendo_maquinaria.data;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import cl.duoc.isy2202.arriendo_maquinaria.domain.Equipo;

public class EquipoData {
  private static final List<Equipo> EQUIPOS = List.of(
      new Equipo(1L,"Tractor John Deere 5050E","Tractor",
          "Tractor mediano, ideal para arado y arrastre.","San Antonio",120000.0,true,"+56 9 1234 5678",
          "https://picsum.photos/seed/tractor/600/400"),
      new Equipo(2L,"Cosechadora New Holland TC5.80","Cosechadora",
          "Cosecha de granos con buen rendimiento.","Melipilla",350000.0,false,"+56 9 8765 4321",
          "https://picsum.photos/seed/cosechadora/600/400"),
      new Equipo(3L,"Rastra de Discos 24","Implemento",
          "Rastra para preparación de suelo.","Buin",60000.0,true,"+56 9 2222 3333",
          "https://picsum.photos/seed/rastra/600/400")
  );

  public static List<Equipo> findAll() {
    return EQUIPOS;
  }

  public static Optional<Equipo> findById(Long id) {
    return EQUIPOS.stream().filter(e -> e.getId().equals(id)).findFirst();
  }

  public static List<Equipo> search(String nombre, String categoria, String ubicacion, Double precioMax) {
    return EQUIPOS.stream().filter(e ->
        (nombre == null || e.getNombre().toLowerCase().contains(nombre.toLowerCase())) &&
        (categoria == null || e.getCategoria().toLowerCase().contains(categoria.toLowerCase())) &&
        (ubicacion == null || e.getUbicacion().toLowerCase().contains(ubicacion.toLowerCase())) &&
        (precioMax == null || e.getPrecioDia() <= precioMax)
    ).collect(Collectors.toList());
  }
}