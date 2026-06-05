package com.example.videojuegosparcial.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "videojuego")
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String genero;
    private Double precio;
@ManyToOne
@JoinColumn(name = "desarrollador_id")
 private Desarrollador desarrollador;

 @ManyToOne
@JoinColumn(name = "categoria_id")
private Categoria categoria;

@ManyToMany
@JoinTable(
    name = "videojuego_plataforma",
    joinColumns = @JoinColumn(name = "videojuego_id"),
    inverseJoinColumns = @JoinColumn(name = "plataforma_id")
)
private List<Plataforma> plataformas;

    public Videojuego() {
    }

    public Videojuego(Long id, String nombre, String genero, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    public Desarrollador getDesarrollador() {
    return desarrollador;
}

    public void setDesarrollador(Desarrollador desarrollador) {
    this.desarrollador = desarrollador;
}
public Categoria getCategoria() {
    return categoria;
}

public void setCategoria(Categoria categoria) {
    this.categoria = categoria;
}
public List<Plataforma> getPlataformas() {
    return plataformas;
}

public void setPlataformas(List<Plataforma> plataformas) {
    this.plataformas = plataformas;
}
}