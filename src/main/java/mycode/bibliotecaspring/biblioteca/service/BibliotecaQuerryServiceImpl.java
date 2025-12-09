package mycode.bibliotecaspring.biblioteca.service;

import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaListResponse;
import mycode.bibliotecaspring.biblioteca.models.Biblioteca;
import mycode.bibliotecaspring.biblioteca.repository.BibliotecaRepository;
import mycode.bibliotecaspring.mappers.BibliotecaMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BibliotecaQuerryServiceImpl implements BibliotecaQuerryService {
    private final BibliotecaRepository repository;
    private final BibliotecaMapper mapper;

    public BibliotecaQuerryServiceImpl(BibliotecaRepository repository, BibliotecaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public BibliotecaListResponse findAllBiblioteci() {
        List<Biblioteca> list = repository.findAll();
        return new BibliotecaListResponse(mapper.mapBibliotecaListToDtoList(list));
    }
}
