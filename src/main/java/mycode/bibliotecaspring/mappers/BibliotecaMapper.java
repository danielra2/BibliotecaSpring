package mycode.bibliotecaspring.mappers;

import mycode.bibliotecaspring.autor.dtos.AutorDto;
import mycode.bibliotecaspring.autor.models.Autor;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaDto;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaResponse;
import mycode.bibliotecaspring.biblioteca.models.Biblioteca;
import mycode.bibliotecaspring.carte.dtos.CarteDto;
import mycode.bibliotecaspring.carte.dtos.CarteResponse;
import mycode.bibliotecaspring.carte.models.Carte;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Component

public class BibliotecaMapper {
    private String nvl(String s){return s==null?"":s;}

    // --- CARTE MAPPERS ---
    public CarteDto mapCarteToCarteDto(Carte c){
        Objects.requireNonNull(c,"Carte entity is null");
        return new CarteDto(nvl(c.getTitlu()),nvl(c.getIsbn()),c.getAnPublicare());
    }
    public List<CarteDto> mapCarteListToDtoList(List<Carte>list){
        if(list==null)return List.of();
        return list.stream().map(this::mapCarteToCarteDto).toList();
    }
    public Set<CarteDto> mapCarteSetToDtoSet(Set<Carte>set){
        if(set==null)return Set.of();
        return set.stream().map(this::mapCarteToCarteDto).collect(Collectors.toSet());
    }
    public CarteResponse mapCarteToCarteResponse(Carte c){
        Objects.requireNonNull(c,"Carte entity is null");
        return new CarteResponse(
                c.getId(),
                nvl(c.getTitlu()),
                nvl(c.getIsbn()),
                c.getAnPublicare()
        );
    }
    // de la lista de entitati la lista de certe response dto

    public List<CarteResponse>mapCarteListToResponseList(List<Carte>list){
        if(list==null)return List.of();
        return list.stream().map(this::mapCarteToCarteResponse).toList();
    }


    // --- AUTOR MAPPERS ---
    public AutorDto mapAutorToAutorDto(Autor a){
        Objects.requireNonNull(a,"Autor entity is null");
        Set<CarteDto>carti=mapCarteSetToDtoSet(a.getCarti());
        return new AutorDto(nvl(a.getNume()),nvl(a.getPrenume()),carti);
    }
    public List<AutorDto>mapAutorListToDtoList(List<Autor>list){
        if(list==null)return List.of();
        return list.stream().map(this::mapAutorToAutorDto).toList();
    }
    public Set<AutorDto>mapAutorSetToDtoSet(Set<Autor>set){
        if(set==null)return Set.of();
        return set.stream().map(this::mapAutorToAutorDto).collect(Collectors.toSet());
    }


    // --- BIBLIOTECA MAPPERS ---
    public BibliotecaDto mapBibliotecaToBibliotecaDto(Biblioteca b){
        Objects.requireNonNull(b,"Biblioteca entity is null");
        Set<AutorDto>autori=mapAutorSetToDtoSet(b.getAutori());
        return new BibliotecaDto(nvl(b.getNume()),autori);
    }
    public List<BibliotecaDto>mapBibliotecaListToDtoList(List<Biblioteca>list){
        if(list==null)return List.of();
        return list.stream().map(this::mapBibliotecaToBibliotecaDto).toList();
    }

    public BibliotecaResponse mapBibliotecaToBibliotecaResponse(Biblioteca b){
        Objects.requireNonNull(b,"Biblioteca entity is null");
        Set<AutorDto>autori=mapAutorSetToDtoSet(b.getAutori());
        return new BibliotecaResponse(
                b.getId(),
                nvl(b.getNume()),
                autori

        );
    }

    public List<BibliotecaResponse>mapBibliotecaListToResponseList(List<Biblioteca>list){
        if(list==null)return List.of();
        return list.stream().map(this::mapBibliotecaToBibliotecaResponse).toList();
    }
    public Biblioteca mapBibliotecaDtoToBiblioteca(BibliotecaDto dto){
        Objects.requireNonNull(dto,"Biblioteca DTO is null");
        Biblioteca b=new Biblioteca();
        b.setNume(dto.nume());
        b.setAutori(dto.autori());
    }

}
