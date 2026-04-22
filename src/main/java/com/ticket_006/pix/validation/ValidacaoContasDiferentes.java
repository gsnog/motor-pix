package com.ticket_006.pix.validation;

import com.ticket_006.pix.validation.dto.TransferenciaRequestDTO;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoContasDiferentes implements ValidacaoTransferencia{

    @Override
    public void validar(TransferenciaRequestDTO dto){
        if(dto.contaOrigemId().equals(dto.contaDestinoId())){
            throw new IllegalArgumentException("A conta de origem não pode ser a mesma de destino.");
        }
    }
}
