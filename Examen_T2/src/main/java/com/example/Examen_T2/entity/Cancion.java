package com.example.Examen_T2.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cancion")
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cancion")
    private Long id;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "duracion_segundos")
    private Integer duracionSegundos;

    @Column(name = "fecha_lanzamiento")
    private LocalDate fechaLanzamiento;

    @Column(name = "numero_reproducciones", nullable = false)
    private Integer numeroReproducciones = 0;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_artista", nullable = false)
    private Artista artista;

    public Cancion() {}

    public Cancion(String titulo, Integer duracionSegundos, LocalDate fechaLanzamiento, Artista artista) {
        this.titulo = titulo;
        this.duracionSegundos = duracionSegundos;
        this.fechaLanzamiento = fechaLanzamiento;
        this.artista = artista;
        this.numeroReproducciones = 0;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getDuracionSegundos() { return duracionSegundos; }
    public void setDuracionSegundos(Integer duracionSegundos) { this.duracionSegundos = duracionSegundos; }

    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }

    public Integer getNumeroReproducciones() { return numeroReproducciones; }
    public void setNumeroReproducciones(Integer numeroReproducciones) { this.numeroReproducciones = numeroReproducciones; }

    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }

    @Override
    public String toString() {
        return "Cancion{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", duracionSegundos=" + duracionSegundos +
                ", fechaLanzamiento=" + fechaLanzamiento +
                ", numeroReproducciones=" + numeroReproducciones +
                ", artista=" + (artista != null ? artista.getNombreArtista() : "null") +
                '}';
    }
}
