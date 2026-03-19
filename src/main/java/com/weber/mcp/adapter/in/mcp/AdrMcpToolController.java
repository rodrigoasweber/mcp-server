package com.weber.mcp.adapter.in.mcp;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.in.BuscarAdrsPorAssuntoUseCase;

@RestController
@RequestMapping("/mcp/tools/adrs")
public class AdrMcpToolController {

	private final BuscarAdrsPorAssuntoUseCase buscarAdrsPorAssuntoUseCase;

	public AdrMcpToolController(BuscarAdrsPorAssuntoUseCase buscarAdrsPorAssuntoUseCase) {
		this.buscarAdrsPorAssuntoUseCase = buscarAdrsPorAssuntoUseCase;
	}

	@GetMapping("/search")
	public List<AdrSummary> buscarPorAssunto(
			@RequestParam String assunto,
			@RequestParam(required = false) Integer limite) {
		return buscarAdrsPorAssuntoUseCase.executar(assunto, limite);
	}
}