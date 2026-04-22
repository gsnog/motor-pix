package com.ticket_006.pix.validation;

import com.ticket_006.pix.validation.dto.TransferenciaRequestDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ValidacaoValorPositivo implements ValidacaoTransferencia{

    @Override
    public void validar(TransferenciaRequestDTO dto){
        if(dto.valor().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("O valor do PIX deve ser maior que zero");
        }
    }
}
