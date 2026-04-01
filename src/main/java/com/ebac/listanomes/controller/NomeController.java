package com.ebac.listanomes.controller;

import com.ebac.listanomes.dto.ApiResponse;
import com.ebac.listanomes.dto.CreateNomeRequest;
import com.ebac.listanomes.dto.UpdateNomeRequest;
import com.ebac.listanomes.entity.NomeEntity;
import com.ebac.listanomes.service.NomeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/nomes")
@Validated
public class NomeController {

    private final NomeService nomeService;

    public NomeController(NomeService nomeService) {
        this.nomeService = nomeService;
    }

    @PostMapping
    public ResponseEntity<NomeEntity> inserir(@Valid @RequestBody CreateNomeRequest request) {
        NomeEntity salvo = nomeService.inserir(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<NomeEntity>> listarTodos() {
        return ResponseEntity.ok(nomeService.listarTodos());
    }

    @PutMapping
    public ResponseEntity<ApiResponse> atualizar(@Valid @RequestBody UpdateNomeRequest request) {
        return ResponseEntity.ok(nomeService.atualizar(request));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse> deletarPorNome(@RequestParam @NotBlank(message = "O parâmetro nome é obrigatório.") String nome) {
        return ResponseEntity.ok(nomeService.deletarPorNome(nome));
    }
}
