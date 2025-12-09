package mycode.bibliotecaspring.autor.models;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mycode.bibliotecaspring.biblioteca.models.Biblioteca;
import mycode.bibliotecaspring.carte.models.Carte;

import java.util.HashSet;
import java.util.Set;
@Entity
@Table(name="autor")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Autor{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=255)
    private String nume;

    @Column(nullable=false,length=255)
    private String prenume;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="biblioteca_id")
    private Biblioteca biblioteca;

    @OneToMany(
            mappedBy="autor",
            cascade=CascadeType.ALL,
            orphanRemoval=true
    )
    private Set<Carte>carti=new HashSet<>();

    public void addCarte(Carte carte){
        carti.add(carte);
        carte.setAutor(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public Set<Carte> getCarti() {
        return carti;
    }

    public void setCarti(Set<Carte> carti) {
        this.carti = carti;
    }
}