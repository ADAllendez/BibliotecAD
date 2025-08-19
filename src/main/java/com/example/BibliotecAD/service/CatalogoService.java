package com.example.BibliotecAD.service;

import com.example.BibliotecAD.api.AutorApi;
import com.example.BibliotecAD.api.LibroApi;
import com.example.BibliotecAD.api.RespuestaLibros;
import com.example.BibliotecAD.modelo.Autor;
import com.example.BibliotecAD.modelo.Libro;
import com.example.BibliotecAD.repositorio.AutorRepo;
import com.example.BibliotecAD.repositorio.LibroRepo;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class CatalogoService {

    private final AutorRepo autorRepo;
    private final LibroRepo libroRepo;
    private final ConsumoAPI consumoAPI;

    // <-- clave: no fallar con campos desconocidos
    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public CatalogoService(AutorRepo autorRepo, LibroRepo libroRepo, ConsumoAPI consumoAPI) {
        this.autorRepo = autorRepo;
        this.libroRepo = libroRepo;
        this.consumoAPI = consumoAPI;
    }

    @Transactional
    public String buscarYGuardarPorTitulo(String tituloBuscado) {
        try {
            String q = URLEncoder.encode(tituloBuscado, StandardCharsets.UTF_8.name());
            String url = "https://gutendex.com/books/?search=" + q;

            String json = consumoAPI.obtenerDatos(url);

            RespuestaLibros r = mapper.readValue(json, RespuestaLibros.class);
            if (r.getResults() == null || r.getResults().isEmpty()) {
                return "No se encontraron resultados.";
            }

            LibroApi primero = r.getResults().get(0);

            AutorApi a = (primero.getAuthors() != null && !primero.getAuthors().isEmpty())
                    ? primero.getAuthors().get(0) : null;

            String nombreAutor = (a != null && a.getName() != null) ? a.getName() : "Autor desconocido";
            Integer nac = (a != null) ? a.getBirth_year() : null;
            Integer def = (a != null) ? a.getDeath_year() : null;

            Autor autor = autorRepo.findByNombreIgnoreCase(nombreAutor)
                    .orElseGet(() -> autorRepo.save(new Autor(nombreAutor, nac, def)));

            String idioma = (primero.getLanguages() != null && !primero.getLanguages().isEmpty())
                    ? primero.getLanguages().get(0)
                    : "desconocido";

            String titulo = primero.getTitle();
            if (titulo == null || titulo.isBlank()) {
                return "Resultado inválido: título vacío.";
            }
            Integer descargas = (primero.getDownload_count() != null) ? primero.getDownload_count() : 0;

            if (libroRepo.existsByTituloIgnoreCaseAndAutor_Id(titulo, autor.getId())) {
                return "El libro ya estaba guardado: " + titulo + " (" + nombreAutor + ")";
            }

            Libro libro = new Libro(titulo, idioma, descargas, autor);
            libroRepo.save(libro);

            return "Guardado: " + titulo + " - " + nombreAutor + " [" + idioma + "], descargas=" + descargas;

        } catch (Exception e) {
            return "Error al procesar la búsqueda: " + e.getMessage();
        }
    }

    public List<Libro> listarLibros() { return libroRepo.findAllConAutor(); }
    public List<Autor> listarAutores() { return autorRepo.findAll(); }
    public List<Autor> listarAutoresVivosEn(Integer anio) { return autorRepo.autoresVivosEn(anio); }
    public List<Libro> listarLibrosPorIdioma(String idioma) { return libroRepo.findByIdiomaConAutor(idioma); }
}
