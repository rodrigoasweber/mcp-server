package com.weber.mcp.domain.port.in;

import java.util.List;

import com.weber.mcp.domain.model.AdrSummary;

public interface ListarAdrsUseCase {

	List<AdrSummary> executar();
}
