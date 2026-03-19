package com.weber.mcp.adapter.in.mcp;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.in.ConsultarAdrPorIdUseCase;
import com.weber.mcp.domain.port.in.ListarAdrsUseCase;

@RestController
@RequestMapping("/mcp/resources/adrs")
public class AdrMcpResourceController {

	private final ListarAdrsUseCase listarAdrsUseCase;
	private final ConsultarAdrPorIdUseCase consultarAdrPorIdUseCase;

	public AdrMcpResourceController(
			ListarAdrsUseCase listarAdrsUseCase,
			ConsultarAdrPorIdUseCase consultarAdrPorIdUseCase) {
		this.listarAdrsUseCase = listarAdrsUseCase;
		this.consultarAdrPorIdUseCase = consultarAdrPorIdUseCase;
	}

	@GetMapping
	public List<AdrSummary> listar() {
		return listarAdrsUseCase.executar();
	}

	@GetMapping("/{id:\\d{4}}")
	public AdrDocument consultarPorId(@PathVariable String id) {
		return consultarAdrPorIdUseCase.executar(id);
	}
}
