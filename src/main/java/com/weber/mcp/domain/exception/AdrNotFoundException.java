package com.weber.mcp.domain.exception;

public class AdrNotFoundException extends RuntimeException {

	public AdrNotFoundException(String id) {
		super("ADR nao encontrada para id: " + id);
	}
}
