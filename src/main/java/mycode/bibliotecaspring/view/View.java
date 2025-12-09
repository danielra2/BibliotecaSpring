package mycode.bibliotecaspring.view;

import mycode.bibliotecaspring.autor.dtos.AutorListResponse;
import mycode.bibliotecaspring.autor.service.AutorQuerryService;
import mycode.bibliotecaspring.biblioteca.dtos.BibliotecaListResponse;
import mycode.bibliotecaspring.biblioteca.service.BibliotecaQuerryService;
import mycode.bibliotecaspring.carte.dtos.CarteDto;
import mycode.bibliotecaspring.carte.dtos.CarteListResponse;
import mycode.bibliotecaspring.carte.dtos.CarteResponse;
import mycode.bibliotecaspring.carte.models.Carte;
import mycode.bibliotecaspring.carte.repository.CarteRepository;
import mycode.bibliotecaspring.carte.service.CarteQuerryService;
import mycode.bibliotecaspring.carte.service.CarteQuerryServiceImpl;
import mycode.bibliotecaspring.mappers.BibliotecaMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
@Component

public class View {
    private final BibliotecaQuerryService bibliotecaQuerryService;
    private final AutorQuerryService autorQuerryService;
    private final CarteRepository carteRepository;
    private final BibliotecaMapper mapper;
    private final Scanner scanner;
    private final CarteQuerryService carteQuerryService;
    private record PaginationInput(int page, int size) { }

    public View(BibliotecaQuerryService bibliotecaQuerryService, AutorQuerryService autorQuerryService, CarteRepository carteRepository, BibliotecaMapper mapper, CarteQuerryService carteQuerryService) {
        this.bibliotecaQuerryService = bibliotecaQuerryService;
        this.autorQuerryService = autorQuerryService;
        this.carteRepository = carteRepository;
        this.mapper = mapper;
        this.carteQuerryService = carteQuerryService;
        this.scanner = new Scanner(System.in);
    }

    public void menu() {
        System.out.println("MeniuBiblioteca");
        System.out.println("1->Afiseaza toate bibliotecile");
        System.out.println("2->Afiseaza toti autorii");
        System.out.println("3->Afiseaza toate cartile");
        System.out.println("0->Iesire");
        System.out.print("Alege o optiune:");
    }

    public void play() {
        boolean merge = true;
        while (merge) {
            this.menu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (choice) {
                    case 1:
                        viewFindAllBiblioteci();
                        break;
                    case 2:
                        viewFindAllAutori();
                        break;
                    case 3:
                        viewFindAllBooks();
                        break;
                    case 0:
                        merge = false;
                        System.out.println("Iesire din  aplicatie.");
                        break;
                    default:
                        System.out.println("Optiune necunoscuta.");
                        break;
                }
            } catch (RuntimeException e) {
                System.out.println("Eroare:" + e.getMessage());
            }
        }
    }

    private void printPageInfo(long totalElements, int totalPages, int pageNumber, int pageSize) {
        System.out.println("Pagina " + (pageNumber + 1) + "/" + Math.max(totalPages, 1) +
                " | Elemente/pagina: " + pageSize +
                " | Total inregistrari: " + totalElements);
    }

    private PaginationInput readPagination() {
        int page = readIntWithDefault("Pagina (>=1)", 1, 1) - 1;
        int size = readIntWithDefault("Dimensiune pagina (>0)", 10, 1);
        return new PaginationInput(page, size);
    }

    // --- INPUT HELPERS ---
    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Introdu un numar intreg valid.");
            }
        }
    }

    private int readIntWithDefault(String prompt, int defaultValue, int minValue) {
        while (true) {
            System.out.print(prompt + " [default " + defaultValue + "]: ");
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                return defaultValue;
            }
            try {
                int parsed = Integer.parseInt(value);
                if (parsed < minValue) {
                    System.out.println("Valoarea trebuie sa fie >= " + minValue + ".");
                    continue;
                }
                return parsed;
            } catch (NumberFormatException e) {
                System.out.println("Introdu un numar valid.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return Long.parseLong(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Introdu un numar valid.");
            }
        }
    }

    private boolean confirm(String prompt) {
        return readLine(prompt).equalsIgnoreCase("da");
    }

    public void viewFindAllBiblioteci() {
        System.out.println("AfiseazaToateBibliotecile");
        BibliotecaListResponse response = bibliotecaQuerryService.findAllBiblioteci();

        if (response.bibliotecaList().isEmpty()) {
            System.out.println("Nu s-a gasit nicio biblioteca.");
            return;
        }

        response.bibliotecaList().forEach(b -> {
            System.out.println("Nume Biblioteca:" + b.nume());
            if (!b.autori().isEmpty()) {
                System.out.println("Autori:");
                b.autori().forEach(a -> {
                    System.out.println("  Autor:" + a.nume() + " " + a.prenume());
                    if (!a.carti().isEmpty()) {
                        System.out.println("    Carti:");
                        a.carti().forEach(c -> {
                            System.out.println(" Titlu:" + c.titlu() + "|ISBN:" + c.isbn());
                        });
                    }
                });
            }
        });
    }

    public void viewFindAllAutori() {
        System.out.println("Afiseaza toti autorii");
        AutorListResponse response = autorQuerryService.findAllAutori();

        if (response.autorList().isEmpty()) {
            System.out.println("Nu s-a gasit niciun autor.");
            return;
        }

        response.autorList().forEach(a -> {
            System.out.println("Autor:" + a.nume() + " " + a.prenume());
            if (!a.carti().isEmpty()) {
                System.out.println("Carti:");
                a.carti().forEach(c -> {
                    System.out.println("  Titlu:" + c.titlu() + "|ISBN:" + c.isbn() + "|An:" + c.anPublicare());
                });
            }
        });
    }

    public void viewFindAllBooks(){
        System.out.println("AFISEAZA TOATE CARTILE");
        PaginationInput paginationInput=readPagination();
        CarteListResponse response=carteQuerryService.findAllCarti(paginationInput.page, paginationInput.size);
        List<CarteResponse>carteResponseList=response.carteList();
        if(carteResponseList==null||carteResponseList.isEmpty()){
            System.out.println("Nu s-a gasit nicio carte pentru pagina selectata");
            return;
        }
        printPageInfo(response.totalElements(),response.totalPages(),response.PageNumber(), response.PageSize());
        carteResponseList.forEach(this::printCarte);
    }

    public void printCarte(CarteResponse carte) {
        if (carte == null) {
            System.out.println("Eroare: Obiectul CarteResponse este null.");
            return;
        }
        System.out.println("📚 Detalii Carte --------------------------");
        System.out.println("  ID: " + carte.id());
        System.out.println("  Titlu: " + carte.titlu());
        System.out.println("  ISBN: " + carte.isbn());
        System.out.println("  An Publicare: " + carte.anPublicare());
        System.out.println("------------------------------------------");
    }

    }


