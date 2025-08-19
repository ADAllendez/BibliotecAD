package com.example.BibliotecAD.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LibroApi {
    private String title;
    private List<String> languages;
    private Integer download_count;
    private List<AutorApi> authors;

    public LibroApi() {}

    public String getTitle() { return title; }
    public List<String> getLanguages() { return languages; }
    public Integer getDownload_count() { return download_count; }
    public List<AutorApi> getAuthors() { return authors; }

    public void setTitle(String title) { this.title = title; }
    public void setLanguages(List<String> languages) { this.languages = languages; }
    public void setDownload_count(Integer download_count) { this.download_count = download_count; }
    public void setAuthors(List<AutorApi> authors) { this.authors = authors; }
}
