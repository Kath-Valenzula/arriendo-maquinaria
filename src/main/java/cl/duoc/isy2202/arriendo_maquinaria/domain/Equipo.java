package cl.duoc.isy2202.arriendo_maquinaria.domain;

public class Equipo {
  private Long id;
  private String nombre;
  private String categoria;
  private String descripcion;
  private String ubicacion;
  private Double precioDia;
  private boolean disponible;
  private String duenoContacto;
  private String fotoUrl;

  public Equipo() {}
  public Equipo(Long id, String nombre, String categoria, String descripcion, String ubicacion,
                Double precioDia, boolean disponible, String duenoContacto, String fotoUrl) {
    this.id = id; this.nombre = nombre; this.categoria = categoria; this.descripcion = descripcion;
    this.ubicacion = ubicacion; this.precioDia = precioDia; this.disponible = disponible;
    this.duenoContacto = duenoContacto; this.fotoUrl = fotoUrl;
  }
  public Long getId() { return id; }
  public String getNombre() { return nombre; }
  public String getCategoria() { return categoria; }
  public String getDescripcion() { return descripcion; }
  public String getUbicacion() { return ubicacion; }
  public Double getPrecioDia() { return precioDia; }
  public boolean isDisponible() { return disponible; }
  public String getDuenoContacto() { return duenoContacto; }
  public String getFotoUrl() { return fotoUrl; }
  public void setId(Long id) { this.id = id; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public void setCategoria(String categoria) { this.categoria = categoria; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
  public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
  public void setPrecioDia(Double precioDia) { this.precioDia = precioDia; }
  public void setDisponible(boolean disponible) { this.disponible = disponible; }
  public void setDuenoContacto(String duenoContacto) { this.duenoContacto = duenoContacto; }
  public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }
}