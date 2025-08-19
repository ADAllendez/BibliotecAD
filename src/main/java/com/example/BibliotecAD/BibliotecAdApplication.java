package com.example.BibliotecAD;

import com.example.BibliotecAD.modelo.Autor;
import com.example.BibliotecAD.modelo.Libro;
import com.example.BibliotecAD.service.CatalogoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class BibliotecAdApplication implements CommandLineRunner {

	private final CatalogoService catalogo;

	public BibliotecAdApplication(CatalogoService catalogo) {
		this.catalogo = catalogo;
	}

	public static void main(String[] args) {
		SpringApplication.run(BibliotecAdApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("\n===== Literalura =====");
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("""
                1) Buscar libro por título (y guardar)
                2) Listar todos los libros
                3) Listar autores
                4) Listar autores vivos en un año
                5) Listar libros por idioma
                0) Salir
                """);
			System.out.print("Opción: ");
			String op = sc.nextLine().trim();

			try {
				switch (op) {
					case "1" -> {
						System.out.print("Título a buscar: ");
						String titulo = sc.nextLine().trim();
						String msg = catalogo.buscarYGuardarPorTitulo(titulo);
						System.out.println(msg);
					}
					case "2" -> {
						List<Libro> libros = catalogo.listarLibros(); // fetch join
						if (libros.isEmpty()) {
							System.out.println("No hay libros.");
						} else {
							libros.forEach(l ->
									System.out.println("[" + l.getId() + "] "
											+ l.getTitulo() + " - "
											+ l.getAutor().getNombre() + " | "
											+ l.getIdioma() + " | descargas=" + l.getDescargas())
							);
						}
					}
					case "3" -> {
						List<Autor> autores = catalogo.listarAutores();
						if (autores.isEmpty()) {
							System.out.println("No hay autores.");
						} else {
							autores.forEach(a -> System.out.println("[" + a.getId() + "] "
									+ a.getNombre() + " ("
									+ (a.getNacimiento() != null ? a.getNacimiento() : "?")
									+ " - "
									+ (a.getFallecimiento() != null ? a.getFallecimiento() : "?")
									+ ")"));
						}
					}
					case "4" -> {
						System.out.print("Año: ");
						Integer anio = Integer.valueOf(sc.nextLine().trim());
						List<Autor> autores = catalogo.listarAutoresVivosEn(anio);
						if (autores.isEmpty()) {
							System.out.println("No hay autores vivos en " + anio);
						} else {
							autores.forEach(a -> System.out.println(a.getNombre()));
						}
					}
					case "5" -> {
						System.out.print("Idioma (ej: es, en, fr): ");
						String idioma = sc.nextLine().trim();
						List<Libro> libros = catalogo.listarLibrosPorIdioma(idioma); // fetch join
						if (libros.isEmpty()) {
							System.out.println("No hay libros en idioma: " + idioma);
						} else {
							libros.forEach(l -> System.out.println(l.getTitulo()
									+ " - " + l.getAutor().getNombre()
									+ " [" + l.getIdioma() + "]"));
						}
					}
					case "0" -> {
						System.out.println("¡Chau!");
						return;
					}
					default -> System.out.println("Opción inválida.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}

			System.out.println();
		}
	}
}
