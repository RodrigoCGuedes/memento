package com.pattern.memento;

import com.pattern.memento.model.Documento;
import com.pattern.memento.service.Historico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MementoApplicationTests {

	private Documento documento;
	private Historico historico;

	@BeforeEach
	void setUp() {
		documento = new Documento("Versão 1: Início");
		historico = new Historico();
	}

	@Test
	void deveArmazenarHistoricoCorretamente() {
		historico.adicionar(documento.salvar());

		documento.setTexto("Versão 2: Modificação");
		historico.adicionar(documento.salvar());

		assertEquals(2, historico.getTamanhoHistorico());
	}

	@Test
	void deveRestaurarEstadoAnterior() {
		historico.adicionar(documento.salvar());

		documento.setTexto("Versão 2");
		historico.adicionar(documento.salvar());

		documento.setTexto("Versão 3");

		documento.restaurar(historico.getMemento(0));

		assertEquals("Versão 1: Início", documento.getTexto());
	}

	@Test
	void deveRetornarExcecaoParaIndiceInvalido() {
		historico.adicionar(documento.salvar());

		Exception exception = assertThrows(IllegalArgumentException.class, () -> {
			historico.getMemento(99);
		});

		assertEquals("Índice inválido", exception.getMessage());
	}
}