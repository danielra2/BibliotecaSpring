package mycode.bibliotecaspring.carte.dtos;

import java.time.LocalDate;

public record CarteResponse(Long id,String titlu, String isbn, LocalDate anPublicare) {
}
