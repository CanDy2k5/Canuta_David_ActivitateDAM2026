package com.example.seminar_8;

public class Imagine {
    private String urlImagine;
    private String descriere;
    private String urlPagina;


    public Imagine(String urlImagine, String descriere, String urlPagina) {
        this.urlImagine = urlImagine;
        this.descriere = descriere;
        this.urlPagina = urlPagina;
    }

    public String getUrlImagine() {
        return urlImagine;
    }

    public void setUrlImagine(String urlImagine) {
        this.urlImagine = urlImagine;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getUrlPagina() {
        return urlPagina;
    }

    public void setUrlPagina(String urlPagina) {
        this.urlPagina = urlPagina;
    }
}
