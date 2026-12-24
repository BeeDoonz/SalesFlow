package com.salesflow.company;

import com.salesflow.company.dto.CompanyRequest;
import com.salesflow.company.dto.CompanyResponse;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CompanyControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JsonMapper jsonMapper;

    @Autowired
    private EntityManager entityManager;

    @Test
    void createsCompanyAndReturnsPersistedValues() throws Exception {
        byte[] body = createCompany("Horizonte Solar")
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsByteArray();

        CompanyResponse response = jsonMapper.readValue(body, CompanyResponse.class);
        assertThat(response.id()).isNotNull();
        assertThat(response.name()).isEqualTo("Horizonte Solar");
        assertThat(response.createdAt()).isNotNull();

        entityManager.clear();
        Company saved = entityManager.find(Company.class, response.id());
        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo(response.name());
        assertThat(saved.getCreatedAt()).isEqualTo(response.createdAt());
    }

    @Test
    void rejectsBlankName() throws Exception {
        createCompany("   ").andExpect(status().isBadRequest());
    }

    @Test
    void rejectsNameLongerThan150Characters() throws Exception {
        createCompany("a".repeat(151)).andExpect(status().isBadRequest());
    }

    private ResultActions createCompany(String name) throws Exception {
        return mockMvc.perform(post("/companies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonMapper.writeValueAsBytes(new CompanyRequest(name))));
    }
}
