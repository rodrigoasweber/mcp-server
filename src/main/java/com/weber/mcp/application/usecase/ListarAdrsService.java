package com.weber.mcp.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.in.ListarAdrsUseCase;
import com.weber.mcp.domain.port.out.AdrRepositoryPort;

@Service
public class ListarAdrsService implements ListarAdrsUseCase {

	private final AdrRepositoryPort adrRepositoryPort;

	public ListarAdrsService(AdrRepositoryPort adrRepositoryPort) {
		this.adrRepositoryPort = adrRepositoryPort;
	}

	@Override
	public List<AdrSummary> executar() {
		return adrRepositoryPort.listar();
	}
}
