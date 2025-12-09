package mycode.bibliotecaspring.biblioteca.service;

import mycode.bibliotecaspring.autor.models.Autor;
import mycode.bibliotecaspring.autor.repository.AutorRepository;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaDto;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaResponse;
import mycode.bibliotecaspring.biblioteca.models.Biblioteca;
import mycode.bibliotecaspring.biblioteca.repository.BibliotecaRepository;
import mycode.bibliotecaspring.carte.repository.CarteRepository;
import mycode.bibliotecaspring.mappers.BibliotecaMapper;

public class BibliotecaCommandServiceImpl implements BibliotecaCommandService {

    private final BibliotecaRepository repository;
    private final CarteRepository carteRepository;
    private final AutorRepository autorRepository;
    private final BibliotecaMapper mapper;

    public BibliotecaCommandServiceImpl(BibliotecaRepository repository, CarteRepository carteRepository, AutorRepository autorRepository, BibliotecaMapper mapper) {
        this.repository = repository;
        this.carteRepository = carteRepository;
        this.autorRepository = autorRepository;
        this.mapper = mapper;
    }


    @Override
    public BibliotecaResponse createBiblioteca(Long AutorId, BibliotecaDto dto) {
        Autor autor=autorRepository.findById(AutorId);
        Biblioteca biblioteca=mapper.

    }
}
