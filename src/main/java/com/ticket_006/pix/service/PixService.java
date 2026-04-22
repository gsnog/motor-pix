package com.ticket_006.pix.service;

import com.ticket_006.pix.validation.ValidacaoTransferencia;
import com.ticket_006.pix.validation.dto.TransferenciaRequestDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PixService {
    private List<ValidacaoTransferencia> validacoes;

    public PixService(List<ValidacaoTransferencia> validacoes){
        this.validacoes = validacoes;
    }

    public void transferir(TransferenciaRequestDTO dto){
        for(ValidacaoTransferencia validacao : validacoes){
            validacao.validar(dto);
        }
        System.out.println("Transferência de R$ " + dto.valor() + " realizada com sucesso!");
    }
}
