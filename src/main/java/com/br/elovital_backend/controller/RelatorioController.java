package com.br.elovital_backend.controller;

import com.br.elovital_backend.dto.RelatorioResponse;
import com.br.elovital_backend.service.RelatorioService;
import jdk.jfr.Registered;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/relatorio")
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/medico/{medicoId}")
    public ResponseEntity<RelatorioResponse> gerarRelatorio(@PathVariable Long medicoId, @RequestParam(required = false, defaultValue = "SETE_DIAS") String periodo) {
        return ResponseEntity.ok(relatorioService.relatorio(medicoId, periodo));
    }
}
