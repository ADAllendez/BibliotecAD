package com.example.BibliotecAD.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RespuestaLibros {
    private Integer count;      // Gutendex lo envía
    private String next;        // Gutendex lo envía
    private String previous;    // Gutendex lo envía
    private List<LibroApi> results;

    public RespuestaLibros() {}

    public Integer getCount() { return count; }
    public String getNext() { return next; }
    public String getPrevious() { return previous; }
    public List<LibroApi> getResults() { return results; }

    public void setCount(Integer count) { this.count = count; }
    public void setNext(String next) { this.next = next; }
    public void setPrevious(String previous) { this.previous = previous; }
    public void setResults(List<LibroApi> results) { this.results = results; }
}
