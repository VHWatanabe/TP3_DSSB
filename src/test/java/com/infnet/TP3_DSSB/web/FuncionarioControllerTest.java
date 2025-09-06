package com.infnet.TP3_DSSB.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.TP3_DSSB.domain.Departamento;
import com.infnet.TP3_DSSB.domain.Funcionario;
import com.infnet.TP3_DSSB.repository.DepartamentoRepository;
import com.infnet.TP3_DSSB.repository.FuncionarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FuncionarioControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;
    @Autowired FuncionarioRepository funcRepo;
    @Autowired DepartamentoRepository depRepo;

    @Test
    void deveCriarListarEDeletarFuncionario() throws Exception {
        Departamento dep = depRepo.findByNome("Engenharia")
                .orElseThrow(() -> new IllegalStateException("Departamento 'Engenharia' não encontrado no data.sql"));

        Funcionario f = Funcionario.builder()
                .nome("Ana")
                .email("ana@empresa.com")
                .salario(5000d)
                .departamento(Departamento.builder().id(dep.getId()).build())
                .build();

        String json = om.writeValueAsString(f);

        String location = mvc.perform(post("/api/funcionarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");

        mvc.perform(get("/api/funcionarios"))
                .andExpect(status().isOk());

        mvc.perform(delete(location))
                .andExpect(status().isNoContent());
    }
}