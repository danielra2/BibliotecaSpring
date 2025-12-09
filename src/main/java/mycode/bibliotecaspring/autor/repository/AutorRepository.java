package mycode.bibliotecaspring.autor.repository;

import mycode.bibliotecaspring.autor.models.Autor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor,Long> {
    @Override
    @EntityGraph(attributePaths="carti")
    List<Autor> findAll();

}
