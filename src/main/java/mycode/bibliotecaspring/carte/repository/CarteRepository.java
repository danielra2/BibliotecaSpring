package mycode.bibliotecaspring.carte.repository;

import mycode.bibliotecaspring.carte.models.Carte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarteRepository extends JpaRepository<Carte,Long> {
    List<Carte> findAll();

}
