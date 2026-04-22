package com.ticket_006.pix.controller;

import com.ticket_006.pix.service.PixService;
import com.ticket_006.pix.validation.dto.TransferenciaRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pix")
public class PixController {
    private PixService pixService;

    public PixController(PixService pixService){
        this.pixService = pixService;
    }

    @PostMapping
    public ResponseEntity<String> transferir(@RequestBody TransferenciaRequestDTO dto){
        pixService.transferir(dto);
        return ResponseEntity.status(HttpStatus.OK).body("PIX em processamento");
    }
}
