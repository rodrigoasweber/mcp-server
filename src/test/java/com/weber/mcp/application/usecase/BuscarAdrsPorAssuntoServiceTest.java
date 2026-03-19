package com.weber.mcp.application.usecase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.out.AdrRepositoryPort;

class BuscarAdrsPorAssuntoServiceTest {

	private final InMemoryAdrRepository repository = new InMemoryAdrRepository();
	private final BuscarAdrsPorAssuntoService service = new BuscarAdrsPorAssuntoService(repository);

	@Test
	void deveDelegarBuscaComLimitePadraoQuandoNaoInformado() {
		service.executar("hexagonal", null);

		assertEquals("hexagonal", repository.assuntoRecebido);
		assertEquals(10, repository.limiteRecebido);
	}

	@Test
	void deveFalharQuandoAssuntoForInvalido() {
		assertThrows(IllegalArgumentException.class, () -> service.executar("   ", 5));
	}

	@Test
	void deveFalharQuandoLimiteForInvalido() {
		assertThrows(IllegalArgumentException.class, () -> service.executar("hexagonal", 0));
	}

	private static class InMemoryAdrRepository implements AdrRepositoryPort {

		private String assuntoRecebido;
		private int limiteRecebido;

		@Override
		public List<AdrSummary> listar() {
			return List.of();
		}

		@Override
		public List<AdrSummary> buscarPorAssunto(String assunto, int limite) {
			this.assuntoRecebido = assunto;
			this.limiteRecebido = limite;
			return List.of();
		}

		@Override
		public AdrDocument buscarPorId(String id) {
			throw new UnsupportedOperationException();
		}
	}
}