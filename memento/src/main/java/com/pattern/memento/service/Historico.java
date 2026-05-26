package com.pattern.memento.service;

import com.pattern.memento.model.DocumentoMemento;
import java.util.ArrayList;
import java.util.List;

public class Historico {

    private final List<DocumentoMemento> mementos = new ArrayList<>();

    public void adicionar(DocumentoMemento memento) {
        this.mementos.add(memento);
    }

    public DocumentoMemento getMemento(int indice) {
        if (indice < 0 || indice >= this.mementos.size()) {
            throw new IllegalArgumentException("Índice inválido");
        }
        return this.mementos.get(indice);
    }

    public int getTamanhoHistorico() {
        return this.mementos.size();
    }
}