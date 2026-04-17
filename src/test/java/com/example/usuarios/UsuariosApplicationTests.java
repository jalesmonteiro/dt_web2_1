package com.example.usuarios;

import com.example.usuarios.entity.Usuario;
import com.example.usuarios.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UsuariosApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @BeforeEach
    void setUp() {
        usuarioRepository.deleteAll();
    }

    @Test
    void deveCriarUsuario() throws Exception {
        String json = """
                {"nome":"João Silva","email":"joao@email.com","senha":"senha123"}
                """;

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.email").value("joao@email.com"))
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveListarTodosUsuarios() throws Exception {
        usuarioRepository.save(new Usuario("Maria", "maria@email.com", "senha123"));
        usuarioRepository.save(new Usuario("Pedro", "pedro@email.com", "senha456"));

        mockMvc.perform(get("/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void deveBuscarUsuarioPorId() throws Exception {
        Usuario salvo = usuarioRepository.save(new Usuario("Ana", "ana@email.com", "senha123"));

        mockMvc.perform(get("/usuarios/" + salvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana"))
                .andExpect(jsonPath("$.email").value("ana@email.com"))
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveRetornar404QuandoUsuarioNaoExiste() throws Exception {
        mockMvc.perform(get("/usuarios/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.erro").value(containsString("999")));
    }

    @Test
    void deveAtualizarUsuario() throws Exception {
        Usuario salvo = usuarioRepository.save(new Usuario("Carlos", "carlos@email.com", "senha123"));
        String json = """
                {"nome":"Carlos Atualizado","email":"carlos.novo@email.com","senha":"novasenha"}
                """;

        mockMvc.perform(put("/usuarios/" + salvo.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Carlos Atualizado"))
                .andExpect(jsonPath("$.email").value("carlos.novo@email.com"))
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveDeletarUsuario() throws Exception {
        Usuario salvo = usuarioRepository.save(new Usuario("Lucas", "lucas@email.com", "senha123"));

        mockMvc.perform(delete("/usuarios/" + salvo.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/usuarios/" + salvo.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveRetornar409QuandoEmailJaCadastrado() throws Exception {
        usuarioRepository.save(new Usuario("Bia", "bia@email.com", "senha123"));
        String json = """
                {"nome":"Beatriz","email":"bia@email.com","senha":"outrasenha"}
                """;

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.erro").value(containsString("bia@email.com")));
    }

    @Test
    void deveRetornar400QuandoDadosInvalidos() throws Exception {
        String json = """
                {"nome":"","email":"email-invalido","senha":"123"}
                """;

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erros").isMap());
    }
}

