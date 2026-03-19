package com.weber.mcp.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.in.BuscarAdrsPorAssuntoUseCase;
import com.weber.mcp.domain.port.out.AdrRepositoryPort;

@Service
public class BuscarAdrsPorAssuntoService implements BuscarAdrsPorAssuntoUseCase {

	private static final int LIMITE_PADRAO = 10;

	private final AdrRepositoryPort adrRepositoryPort;

	public BuscarAdrsPorAssuntoService(AdrRepositoryPort adrRepositoryPort) {
		this.adrRepositoryPort = adrRepositoryPort;
	}

	@Override
	public List<AdrSummary> executar(String assunto, Integer limite) {
		if (assunto == null || assunto.isBlank()) {
			throw new IllegalArgumentException("O assunto e obrigatorio");
		}

		int limiteAplicado = limite == null ? LIMITE_PADRAO : limite;
		if (limiteAplicado <= 0) {
			throw new IllegalArgumentException("O limite deve ser maior que zero");
		}

		return adrRepositoryPort.buscarPorAssunto(assunto.trim(), limiteAplicado);
	}
}