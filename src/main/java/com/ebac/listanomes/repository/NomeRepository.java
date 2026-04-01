package com.ebac.listanomes.repository;

import com.ebac.listanomes.entity.NomeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NomeRepository extends JpaRepository<NomeEntity, Long> {

    List<NomeEntity> findAllByOrderByIdAsc();

    @Modifying
    @Query("update NomeEntity n set n.nome = :novoNome where n.nome = :nomeAtual")
    int atualizarTodosPorNome(@Param("nomeAtual") String nomeAtual, @Param("novoNome") String novoNome);

    long deleteByNome(String nome);
}
