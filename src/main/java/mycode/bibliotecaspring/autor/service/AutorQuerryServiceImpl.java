package mycode.bibliotecaspring.autor.service;

import mycode.bibliotecaspring.autor.dtos.AutorListResponse;
import mycode.bibliotecaspring.autor.models.Autor;
import mycode.bibliotecaspring.autor.repository.AutorRepository;
import mycode.bibliotecaspring.mappers.BibliotecaMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorQuerryServiceImpl implements AutorQuerryService{
    private final AutorRepository repository;
    private final BibliotecaMapper mapper;
    public AutorQuerryServiceImpl(AutorRepository repository,BibliotecaMapper mapper){
        this.repository=repository;
        this.mapper=mapper;
    }

    @Override
    public AutorListResponse findAllAutori() {
        List<Autor> list=repository.findAll();
        return new AutorListResponse(mapper.mapAutorListToDtoList(list));
    }
}
