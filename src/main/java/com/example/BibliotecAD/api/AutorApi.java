package com.example.BibliotecAD.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AutorApi {
    private String name;
    private Integer birth_year;
    private Integer death_year;

    public AutorApi() {}

    public String getName() { return name; }
    public Integer getBirth_year() { return birth_year; }
    public Integer getDeath_year() { return death_year; }

    public void setName(String name) { this.name = name; }
    public void setBirth_year(Integer birth_year) { this.birth_year = birth_year; }
    public void setDeath_year(Integer death_year) { this.death_year = death_year; }
}
