package com.ticket_006.pix.validation.dto;

import java.math.BigDecimal;

public record TransferenciaRequestDTO(Long contaOrigemId, Long contaDestinoId, BigDecimal valor) {
}
