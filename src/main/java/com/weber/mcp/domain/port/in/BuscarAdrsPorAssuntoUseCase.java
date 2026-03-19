package com.weber.mcp.domain.port.in;

import java.util.List;

import com.weber.mcp.domain.model.AdrSummary;

public interface BuscarAdrsPorAssuntoUseCase {

	List<AdrSummary> executar(String assunto, Integer limite);
}