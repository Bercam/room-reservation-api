package com.example.demo.controller.v1;

import com.example.demo.dto.SalaGetResponseDto;
import com.example.demo.dto.SalaRequestDto;
import com.example.demo.dto.SalaResponseDto;
import com.example.demo.enums.StatusSala;
import com.example.demo.service.SalaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SalaController.class)
class SalaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SalaService salaService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Deve criar sala com sucesso")
    void deveCriarSalaComSucesso() throws Exception {
        var request = new SalaRequestDto(30, 1L);
        var response = new SalaResponseDto(1L, StatusSala.ATIVO);

        when(salaService.postSala(any(SalaRequestDto.class))).thenReturn(response);

        mockMvc.perform(post("/sala")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    @DisplayName("Deve buscar sala por ID")
    void deveBuscarSalaPorIdComSucesso() throws Exception {
        var response = new SalaGetResponseDto(1L, StatusSala.ATIVO, 30, 1);

        when(salaService.getSala(1L)).thenReturn(response);

        mockMvc.perform(get("/sala/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.capacidade").value(30));
    }

    @Test
    @DisplayName("Deve rejeitar capacidade nula")
    void deveRejeitarCapacidadeNula() throws Exception {
        var request = new SalaRequestDto(null, 1L);

        mockMvc.perform(post("/sala")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve rejeitar instituição nula")
    void deveRejeitarInstituicaoNula() throws Exception {
        var request = new SalaRequestDto(30, null);

        mockMvc.perform(post("/sala")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
