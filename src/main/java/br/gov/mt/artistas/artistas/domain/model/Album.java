package br.gov.mt.artistas.artistas.domain.model;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "album")
public class Album {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String titulo;

    @ManyToMany(mappedBy = "albums")
    private Set<Artist> artists = new HashSet<>();

    public UUID getId() { return id; }
    public String getTitulo() { return titulo; }
    public Set<Artist> getArtists() { return artists; }

    public void setId(UUID id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setArtists(Set<Artist> artists) { this.artists = artists; }
}
