package com.weber.mcp.domain.port.out;

import java.util.List;

import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.model.AdrSummary;

public interface AdrRepositoryPort {

	List<AdrSummary> listar();

	List<AdrSummary> buscarPorAssunto(String assunto, int limite);

	AdrDocument buscarPorId(String id);
}
