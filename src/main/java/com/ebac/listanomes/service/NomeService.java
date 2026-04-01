package com.ebac.listanomes.service;

import com.ebac.listanomes.dto.ApiResponse;
import com.ebac.listanomes.dto.CreateNomeRequest;
import com.ebac.listanomes.dto.UpdateNomeRequest;
import com.ebac.listanomes.entity.NomeEntity;
import com.ebac.listanomes.repository.NomeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NomeService {

    private final NomeRepository nomeRepository;

    public NomeService(NomeRepository nomeRepository) {
        this.nomeRepository = nomeRepository;
    }

    public NomeEntity inserir(CreateNomeRequest request) {
        NomeEntity nomeEntity = new NomeEntity(request.getNome().trim());
        return nomeRepository.save(nomeEntity);
    }

    public List<NomeEntity> listarTodos() {
        return nomeRepository.findAllByOrderByIdAsc();
    }

    @Transactional
    public ApiResponse atualizar(UpdateNomeRequest request) {
        int totalAtualizado = nomeRepository.atualizarTodosPorNome(
                request.getNomeAtual().trim(),
                request.getNovoNome().trim()
        );

        return new ApiResponse("Nomes atualizados com sucesso.", totalAtualizado);
    }

    @Transactional
    public ApiResponse deletarPorNome(String nome) {
        long totalDeletado = nomeRepository.deleteByNome(nome.trim());
        return new ApiResponse("Nomes deletados com sucesso.", totalDeletado);
    }
}
