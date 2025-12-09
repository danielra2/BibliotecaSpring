package mycode.bibliotecaspring.carte.service;

import mycode.bibliotecaspring.carte.dtos.CarteListResponse;
import mycode.bibliotecaspring.carte.dtos.CarteResponse;
import mycode.bibliotecaspring.carte.models.Carte;
import mycode.bibliotecaspring.carte.repository.CarteRepository;
import mycode.bibliotecaspring.common.pagination.PaginationUtils;
import mycode.bibliotecaspring.mappers.BibliotecaMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

import static mycode.bibliotecaspring.common.pagination.PaginationUtils.fetchPage;

@Service
public class CarteQuerryServiceImpl implements CarteQuerryService{
    private final CarteRepository repository;
    private final BibliotecaMapper mapper;
    public CarteQuerryServiceImpl(CarteRepository repository,BibliotecaMapper mapper){
        this.repository=repository;
        this.mapper=mapper;
    }

    @Override
    public CarteListResponse findAllCarti(int page, int size) {
        Pageable pageable= PaginationUtils.sanitize(page,size, Sort.by("id"));
        Page<Carte> cartePage=fetchPage(repository::findAll,pageable);
        List<CarteResponse>carteResponseList=mapper.mapCarteListToResponseList(cartePage.getContent());

        return new CarteListResponse(
                carteResponseList,
                cartePage.getTotalElements(),
                cartePage.getTotalPages(),
                cartePage.getNumber(),
                cartePage.getSize());
    }

}
