package com.weber.mcp.application.usecase;

import org.springframework.stereotype.Service;

import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.port.in.ConsultarAdrPorIdUseCase;
import com.weber.mcp.domain.port.out.AdrRepositoryPort;

@Service
public class ConsultarAdrPorIdService implements ConsultarAdrPorIdUseCase {

	private final AdrRepositoryPort adrRepositoryPort;

	public ConsultarAdrPorIdService(AdrRepositoryPort adrRepositoryPort) {
		this.adrRepositoryPort = adrRepositoryPort;
	}

	@Override
	public AdrDocument executar(String id) {
		return adrRepositoryPort.buscarPorId(id);
	}
}
