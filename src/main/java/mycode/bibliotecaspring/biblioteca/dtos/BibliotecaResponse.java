package mycode.bibliotecaspring.biblioteca.dtos;

import mycode.bibliotecaspring.autor.dtos.AutorDto;

import java.util.Set;

public record BibliotecaResponse(Long id,String nume, Set<AutorDto> autori) {
}
