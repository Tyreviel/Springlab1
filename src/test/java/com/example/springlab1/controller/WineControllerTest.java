package com.example.springlab1.controller;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.service.WineService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class WineControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WineService wineService;

    @Test
    void listWines_shouldReturnListView() throws Exception {
        mockMvc.perform(get("/wines"))
                .andExpect(status().isOk())
                .andExpect(view().name("wine-list"))
                .andExpect(model().attributeExists("wines"));
    }

    @Test
    void showAddForm_shouldReturnAddFormView() throws Exception {
        mockMvc.perform(get("/wines/add"))
                .andExpect(status().isOk())
                .andExpect(view().name("wine-add-form"))
                .andExpect(model().attributeExists("wine"));
    }

    @Test
    void createWine_shouldRedirectWhenValid() throws Exception {
        mockMvc.perform(post("/wines/create")
                .param("name", "Chardonnay Selection")
                .param("grapes", "Chardonnay")
                .param("vintageYear", "2020")
                .param("country", "France")
                .param("region", "Chablis")
                .param("appellation", "Chablis Grand Cru")
                .param("producer", "Laroche"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/wines"));
    }

    @Test
    void createWine_shouldShowFormWhenInvalid() throws Exception {
        mockMvc.perform(post("/wines/create")
                .param("grapes", "")) // Invalid: blank grapes
                .andExpect(status().isOk())
                .andExpect(view().name("wine-add-form"))
                .andExpect(model().hasErrors());
    }
}
