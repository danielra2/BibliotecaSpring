package mycode.bibliotecaspring.carte.service;

import mycode.bibliotecaspring.carte.dtos.CarteListResponse;

public interface CarteQuerryService {
    CarteListResponse findAllCarti(int page,int size);
}
