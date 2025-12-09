package mycode.bibliotecaspring.biblioteca.service;

import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaDto;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaResponse;

public interface BibliotecaCommandService {
    BibliotecaResponse createBiblioteca(Long bibliotecaId, BibliotecaDto dto);


}
