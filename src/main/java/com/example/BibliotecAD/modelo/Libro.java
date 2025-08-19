package com.example.BibliotecAD.modelo;

import jakarta.persistence.*;

@Entity
@Table(
        name = "libro",
        uniqueConstraints = {
                @UniqueConstraint(name = "ux_libro_titulo_autor", columnNames = {"titulo", "autor_id"})
        }
)
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255, nullable = false)
    private String titulo;

    @Column(length = 10, nullable = false)
    private String idioma;

    @Column(nullable = false)
    private Integer descargas = 0;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_libro_autor"))
    private Autor autor;

    public Libro() {}

    public Libro(String titulo, String idioma, Integer descargas, Autor autor) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.descargas = descargas;
        this.autor = autor;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public Integer getDescargas() { return descargas; }
    public Autor getAutor() { return autor; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public void setDescargas(Integer descargas) { this.descargas = descargas; }
    public void setAutor(Autor autor) { this.autor = autor; }
}
