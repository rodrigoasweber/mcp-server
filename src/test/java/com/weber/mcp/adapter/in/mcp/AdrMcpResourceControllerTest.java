package com.weber.mcp.adapter.in.mcp;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestPropertySource(properties = {
		"mcp.adr.directory=src/test/resources/adrs",
		"server.port=18080" })
class AdrMcpResourceControllerTest {

	private final HttpClient httpClient = HttpClient.newHttpClient();

	@Test
	void deveListarAdrsOrdenadasPorId() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:18080/mcp/resources/adrs"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(200, response.statusCode());
		assertTrue(response.body().contains("\"id\":\"0001\""));
		assertTrue(response.body().contains("\"id\":\"0004\""));
		assertTrue(response.body().indexOf("\"id\":\"0001\"") < response.body().indexOf("\"id\":\"0004\""));
	}

	@Test
	void deveConsultarAdrExistentePorId() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:18080/mcp/resources/adrs/0004"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(200, response.statusCode());
		assertTrue(response.body().contains("\"id\":\"0004\""));
		assertTrue(response.body().contains("Adocao de Spec-Driven Design com OpenSpec no Projeto MCP"));
	}

	@Test
	void deveRetornar404QuandoAdrNaoExiste() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:18080/mcp/resources/adrs/9999"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(404, response.statusCode());
		assertTrue(response.body().contains("ADR nao encontrada para id: 9999"));
	}

	@Test
	void deveBuscarAdrsPorAssunto() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(
				URI.create("http://localhost:18080/mcp/tools/adrs/search?assunto=hexagonal"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(200, response.statusCode());
		assertTrue(response.body().contains("\"id\":\"0001\""));
	}

	@Test
	void deveAplicarLimiteNaBuscaPorAssunto() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(
				URI.create("http://localhost:18080/mcp/tools/adrs/search?assunto=projeto&limite=1"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(200, response.statusCode());
		assertTrue(response.body().contains("\"id\":\"0001\""));
		assertTrue(!response.body().contains("\"id\":\"0004\""));
	}

	@Test
	void deveRetornar400QuandoAssuntoForInvalido() throws IOException, InterruptedException {
		HttpRequest request = HttpRequest.newBuilder(
				URI.create("http://localhost:18080/mcp/tools/adrs/search?assunto=%20%20%20"))
				.GET()
				.build();

		HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		assertEquals(400, response.statusCode());
		assertTrue(response.body().contains("O assunto e obrigatorio"));
	}
}
