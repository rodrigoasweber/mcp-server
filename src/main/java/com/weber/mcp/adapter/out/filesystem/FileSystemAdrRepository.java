package com.weber.mcp.adapter.out.filesystem;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import com.weber.mcp.domain.exception.AdrNotFoundException;
import com.weber.mcp.domain.model.AdrDocument;
import com.weber.mcp.domain.model.AdrSummary;
import com.weber.mcp.domain.port.out.AdrRepositoryPort;

@Repository
public class FileSystemAdrRepository implements AdrRepositoryPort {

	private static final Pattern ADR_FILE_PATTERN = Pattern.compile("^(\\d{4})-.*\\.md$");
	private static final Pattern TITLE_PATTERN = Pattern.compile("^#\\s*ADR\\s+\\d{4}:\\s*(.+)$");
	private static final Pattern STATUS_PATTERN = Pattern.compile("^-\\s*Status:\\s*(.+)$");
	private static final Pattern DATE_PATTERN = Pattern.compile("^-\\s*Date:\\s*(.+)$");

	private final Path adrDirectory;

	public FileSystemAdrRepository(@Value("${mcp.adr.directory:adrs}") String adrDirectory) {
		this.adrDirectory = Path.of(adrDirectory);
	}

	@Override
	public List<AdrSummary> listar() {
		try {
			if (!Files.exists(adrDirectory)) {
				return List.of();
			}

			return Files.list(adrDirectory)
					.filter(Files::isRegularFile)
					.filter(path -> ADR_FILE_PATTERN.matcher(path.getFileName().toString()).matches())
					.map(this::toSummary)
					.sorted(Comparator.comparing(AdrSummary::id))
					.toList();
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao listar ADRs", ex);
		}
	}

	@Override
	public List<AdrSummary> buscarPorAssunto(String assunto, int limite) {
		String termo = assunto.toLowerCase(Locale.ROOT);

		try {
			if (!Files.exists(adrDirectory)) {
				return List.of();
			}

			return Files.list(adrDirectory)
					.filter(Files::isRegularFile)
					.filter(path -> ADR_FILE_PATTERN.matcher(path.getFileName().toString()).matches())
					.map(this::toIndexedAdr)
					.map(indexed -> new AdrMatch(indexed.summary(), calculateRelevance(indexed, termo)))
					.filter(match -> match.relevance() > 0)
					.sorted(
							Comparator.comparingInt(AdrMatch::relevance).reversed()
									.thenComparing(match -> match.summary().id()))
					.limit(limite)
					.map(AdrMatch::summary)
					.toList();
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao buscar ADRs por assunto", ex);
		}
	}

	@Override
	public AdrDocument buscarPorId(String id) {
		Path filePath = findById(id);
		if (filePath == null) {
			throw new AdrNotFoundException(id);
		}

		try {
			String content = Files.readString(filePath, StandardCharsets.UTF_8);
			AdrMetadata metadata = extractMetadata(filePath, content);
			return new AdrDocument(metadata.id(), metadata.titulo(), metadata.status(), metadata.data(), metadata.caminho(), content);
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao ler ADR por id", ex);
		}
	}

	private Path findById(String id) {
		try {
			if (!Files.exists(adrDirectory)) {
				return null;
			}

			return Files.list(adrDirectory)
					.filter(Files::isRegularFile)
					.filter(path -> path.getFileName().toString().startsWith(id + "-"))
					.findFirst()
					.orElse(null);
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao buscar arquivo ADR", ex);
		}
	}

	private AdrSummary toSummary(Path filePath) {
		try {
			String content = Files.readString(filePath, StandardCharsets.UTF_8);
			AdrMetadata metadata = extractMetadata(filePath, content);
			return new AdrSummary(metadata.id(), metadata.titulo(), metadata.status(), metadata.data(), metadata.caminho());
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao montar resumo da ADR", ex);
		}
	}

	private AdrIndexed toIndexedAdr(Path filePath) {
		try {
			String content = Files.readString(filePath, StandardCharsets.UTF_8);
			AdrMetadata metadata = extractMetadata(filePath, content);
			AdrSummary summary = new AdrSummary(metadata.id(), metadata.titulo(), metadata.status(), metadata.data(), metadata.caminho());
			return new AdrIndexed(summary, content);
		} catch (IOException ex) {
			throw new IllegalStateException("Falha ao indexar ADR para busca", ex);
		}
	}

	private AdrMetadata extractMetadata(Path filePath, String content) {
		String fileName = filePath.getFileName().toString();
		Matcher idMatcher = ADR_FILE_PATTERN.matcher(fileName);
		String id = idMatcher.matches() ? idMatcher.group(1) : "unknown";

		String titulo = extractLine(content, TITLE_PATTERN, "Sem titulo");
		String status = extractLine(content, STATUS_PATTERN, "Unknown");
		String data = extractLine(content, DATE_PATTERN, "Unknown");
		String caminho = filePath.toString().replace('\\', '/');
		return new AdrMetadata(id, titulo, status, data, caminho);
	}

	private String extractLine(String content, Pattern pattern, String defaultValue) {
		return content.lines()
				.map(String::trim)
				.map(pattern::matcher)
				.filter(Matcher::matches)
				.map(matcher -> matcher.group(1).trim())
				.findFirst()
				.orElse(defaultValue);
	}

	private int calculateRelevance(AdrIndexed indexed, String term) {
		String titulo = indexed.summary().titulo().toLowerCase(Locale.ROOT);
		String conteudo = indexed.content().toLowerCase(Locale.ROOT);
		return countOccurrences(titulo, term) * 3 + countOccurrences(conteudo, term);
	}

	private int countOccurrences(String source, String term) {
		int count = 0;
		int fromIndex = 0;
		while (true) {
			int idx = source.indexOf(term, fromIndex);
			if (idx < 0) {
				break;
			}
			count++;
			fromIndex = idx + term.length();
		}
		return count;
	}

	private record AdrMetadata(String id, String titulo, String status, String data, String caminho) {
	}

	private record AdrIndexed(AdrSummary summary, String content) {
	}

	private record AdrMatch(AdrSummary summary, int relevance) {
	}
}
