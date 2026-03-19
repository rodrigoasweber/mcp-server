package com.weber.mcp.domain.port.in;

import com.weber.mcp.domain.model.AdrDocument;

public interface ConsultarAdrPorIdUseCase {

	AdrDocument executar(String id);
}
