package mycode.bibliotecaspring.biblioteca.repository;

import mycode.bibliotecaspring.biblioteca.models.Biblioteca;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BibliotecaRepository extends JpaRepository<Biblioteca,Long> {
    @Override
    @EntityGraph(attributePaths={"autori","autori.carti"})
    List<Biblioteca> findAll();

}
