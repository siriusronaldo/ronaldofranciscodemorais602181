package br.gov.mt.artistas.artistas.domain.model;
import jakarta.persistence.*;
import java.util.UUID;
import java.util.Set;

@Entity
@Table(name = "artist")
public class Artist {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ArtistType tipo;

    @ManyToMany
    @JoinTable (
            name = "artist_album",
            joinColumns = @JoinColumn(name = "artist_id"),
            inverseJoinColumns = @JoinColumn(name = "album_id")
    )

    private Set<Album> albums; // <-- Relacionamento ManyToMany precisa de um campo e tipo de coleção

    // Construtor padrão público ou protegido, obrigatório pela JPA
    public Artist() {
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public ArtistType getTpo() {
        return tipo;
    }

}

