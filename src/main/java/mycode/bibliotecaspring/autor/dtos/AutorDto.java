package mycode.bibliotecaspring.autor.dtos;

import mycode.bibliotecaspring.carte.dtos.CarteDto;

import java.util.Set;

public record AutorDto(String nume, String prenume, Set<CarteDto> carti) {

}
