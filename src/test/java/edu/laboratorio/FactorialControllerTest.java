
package edu.laboratorio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FactorialController.class)
@Import(FactorialService.class)
class FactorialControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeRetornarResultadosDeLosTresAlgoritmos() throws Exception {

        mockMvc.perform(get("/api/factorial/5"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.numero").value(5))
                .andExpect(jsonPath("$.iterativo").value("120"))
                .andExpect(jsonPath("$.recursivo").value("120"))
                .andExpect(jsonPath("$.funcional").value("120"));
    }

    @Test
    void debeRetornarFactorialDeCero() throws Exception {

        mockMvc.perform(get("/api/factorial/0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numero").value(0))
                .andExpect(jsonPath("$.iterativo").value("1"))
                .andExpect(jsonPath("$.recursivo").value("1"))
                .andExpect(jsonPath("$.funcional").value("1"));
    }


@Test
void debeRechazarNumeroNegativoConHttp400() throws Exception {

    mockMvc.perform(get("/api/factorial/-1"))
            .andExpect(status().isBadRequest())
            .andExpect(content().contentTypeCompatibleWith(
                    MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message")
                    .value("El número debe estar entre 0 y 20"));
}

@Test
void debeRechazarNumeroMayorAveinteConHttp400() throws Exception {

    mockMvc.perform(get("/api/factorial/21"))
            .andExpect(status().isBadRequest())
            .andExpect(content().contentTypeCompatibleWith(
                    MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message")
                    .value("El número debe estar entre 0 y 20"));
}


}
