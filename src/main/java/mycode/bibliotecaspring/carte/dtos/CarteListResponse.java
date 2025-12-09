package mycode.bibliotecaspring.carte.dtos;

import java.util.List;

public record CarteListResponse(
        List<CarteResponse> carteList,
        long totalElements,
        int totalPages,
        int PageNumber,
        int PageSize) {
}
