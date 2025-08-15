package com.example.Examen_T2.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "artista")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_artista")
    private Long id;

    @Column(name = "nombre_artista", nullable = false, length = 100)
    private String nombreArtista;

    @Column(name = "pais_origen", length = 50, nullable = false)
    private String paisOrigen;

    @Column(name = "genero_musical", length = 50, nullable = false)
    private String generoMusical;

    @Column(name = "fecha_debut")
    private LocalDate fechaDebut;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Cancion> canciones;

    public Artista() {}

    public Artista(String nombreArtista, String paisOrigen, String generoMusical, LocalDate fechaDebut) {
        this.nombreArtista = nombreArtista;
        this.paisOrigen = paisOrigen;
        this.generoMusical = generoMusical;
        this.fechaDebut = fechaDebut;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreArtista() { return nombreArtista; }
    public void setNombreArtista(String nombreArtista) { this.nombreArtista = nombreArtista; }

    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }

    public String getGeneroMusical() { return generoMusical; }
    public void setGeneroMusical(String generoMusical) { this.generoMusical = generoMusical; }

    public LocalDate getFechaDebut() { return fechaDebut; }
    public void setFechaDebut(LocalDate fechaDebut) { this.fechaDebut = fechaDebut; }

    public List<Cancion> getCanciones() { return canciones; }
    public void setCanciones(List<Cancion> canciones) { this.canciones = canciones; }

    @Override
    public String toString() {
        return "Artista{" +
                "id=" + id +
                ", nombreArtista='" + nombreArtista + '\'' +
                ", paisOrigen='" + paisOrigen + '\'' +
                ", generoMusical='" + generoMusical + '\'' +
                ", fechaDebut=" + fechaDebut +
                '}';
    }
}
