package com.example.BibliotecAD.repositorio;

import com.example.BibliotecAD.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface LibroRepo extends JpaRepository<Libro, Long> {

    // Para evitar duplicados (coincide con el unique (titulo, autor_id))
    boolean existsByTituloIgnoreCaseAndAutor_Id(String titulo, Long autorId);

    List<Libro> findByIdiomaIgnoreCase(String idioma);

    // Trae libros junto con su autor en una sola query (evita LazyInitializationException)
    @Query("SELECT l FROM Libro l JOIN FETCH l.autor")
    List<Libro> findAllConAutor();

    // Útil si querés listar por idioma sin romper lazy
    @Query("SELECT l FROM Libro l JOIN FETCH l.autor WHERE LOWER(l.idioma) = LOWER(?1)")
    List<Libro> findByIdiomaConAutor(String idioma);
}
