package br.com.baozistore;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:baozi_test;DB_CLOSE_DELAY=-1",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureMockMvc
class BaoziStoreApplicationTests {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    private long cadastrar(String rota, String json) throws Exception {
        String resposta = mvc.perform(post(rota).contentType(MediaType.APPLICATION_JSON).content(json))
            .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return mapper.readTree(resposta).get("id").asLong();
    }

    @Test
    void cadastroConsultaExclusao() throws Exception {
        long cliente = cadastrar("/clientes", "{\"nome\":\"ClienteTeste\",\"clienteDesde\":\"2026-11-30\"}");
        long produto = cadastrar("/produtos", "{\"nome\":\"Baozi tradicional\",\"preco\":8.50,\"estoque\":true}");
        String pedidoJson = String.format("{\"clienteId\":%d,\"produtoId\":%d,\"quantidade\":3}", cliente, produto);
        long pedido = cadastrar("/pedidos", pedidoJson);
        mvc.perform(get("/pedidos/" + pedido)).andExpect(status().isOk())
            .andExpect(jsonPath("$.clienteId").value(cliente))
            .andExpect(jsonPath("$.produtoId").value(produto))
            .andExpect(jsonPath("$.quantidade").value(3));
        String[] rotas = {"/clientes", "/produtos", "/pedidos"};
        long[] ids = {cliente, produto, pedido};
        for (int i = 0; i < rotas.length; i++) {
            mvc.perform(get(rotas[i])).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
            mvc.perform(get(rotas[i] + "/" + ids[i])).andExpect(status().isOk());
        }
        mvc.perform(delete("/clientes/" + cliente)).andExpect(status().isConflict());
        for (int i = rotas.length - 1; i >= 0; i--) {
            mvc.perform(delete(rotas[i] + "/" + ids[i])).andExpect(status().isNoContent());
            mvc.perform(get(rotas[i] + "/" + ids[i])).andExpect(status().isNotFound());
        }
    }
}
