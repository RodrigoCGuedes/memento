package com.pattern.memento.model;

public class Documento {

    private String texto;

    public Documento(String textoInicial) {
        this.texto = textoInicial;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public DocumentoMemento salvar() {
        return new DocumentoMemento(this.texto);
    }

    public void restaurar(DocumentoMemento memento) {
        this.texto = memento.texto();
    }
}