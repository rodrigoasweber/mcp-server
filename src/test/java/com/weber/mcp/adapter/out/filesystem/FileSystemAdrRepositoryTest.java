package com.weber.mcp.adapter.out.filesystem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.weber.mcp.domain.exception.AdrNotFoundException;
import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.model.AdrSummary;

class FileSystemAdrRepositoryTest {

	private final FileSystemAdrRepository repository = new FileSystemAdrRepository("src/test/resources/adrs");

	@Test
	void deveListarMetadadosOrdenadosPorId() {
		List<AdrSummary> adrs = repository.listar();

		assertEquals(2, adrs.size());
		assertEquals("0001", adrs.get(0).id());
		assertEquals("0004", adrs.get(1).id());
		assertEquals("Accepted", adrs.get(0).status());
	}

	@Test
	void deveConsultarConteudoCompletoPorId() {
		AdrDocument doc = repository.buscarPorId("0001");

		assertEquals("0001", doc.id());
		assertEquals("Accepted", doc.status());
		assertEquals("2026-03-09", doc.data());
	}

	@Test
	void deveFalharQuandoIdNaoExiste() {
		assertThrows(AdrNotFoundException.class, () -> repository.buscarPorId("9999"));
	}

	@Test
	void deveBuscarPorAssuntoNoTituloOuConteudo() {
		List<AdrSummary> adrs = repository.buscarPorAssunto("hexagonal", 10);

		assertEquals(1, adrs.size());
		assertEquals("0001", adrs.get(0).id());
	}

	@Test
	void deveRetornarColecaoVaziaQuandoNaoHaCorrespondencia() {
		List<AdrSummary> adrs = repository.buscarPorAssunto("inexistente", 10);

		assertEquals(0, adrs.size());
	}

	@Test
	void deveAplicarLimiteENaEmpateOrdenarPorId() {
		List<AdrSummary> adrs = repository.buscarPorAssunto("projeto", 1);

		assertEquals(1, adrs.size());
		assertEquals("0001", adrs.get(0).id());
	}
}
