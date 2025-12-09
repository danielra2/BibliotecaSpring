package mycode.bibliotecaspring.biblioteca.models;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mycode.bibliotecaspring.autor.models.Autor;

import java.util.HashSet;
import java.util.Set;
@Entity
@Table(name="biblioteca")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Biblioteca{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=255)
    private String nume;

    @OneToMany(
            mappedBy="biblioteca",
            cascade=CascadeType.ALL,
            orphanRemoval=true
    )
    private Set<Autor>autori=new HashSet<>();

    public void addAutor(Autor autor){
        autori.add(autor);
        autor.setBiblioteca(this);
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

    public Set<Autor> getAutori() {
        return autori;
    }

    public void setAutori(Set<Autor> autori) {
        this.autori = autori;
    }
}