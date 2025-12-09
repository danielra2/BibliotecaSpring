package mycode.bibliotecaspring.carte.models;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mycode.bibliotecaspring.autor.models.Autor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
@Entity
@Table(name="carte")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Component
public class Carte{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=255)
    private String titlu;

    @Column(nullable=false,length=255)
    private String isbn;

    @Column(nullable=false)
    private LocalDate anPublicare;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="autor_id")
    private Autor autor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDate getAnPublicare() {
        return anPublicare;
    }

    public void setAnPublicare(LocalDate anPublicare) {
        this.anPublicare = anPublicare;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}