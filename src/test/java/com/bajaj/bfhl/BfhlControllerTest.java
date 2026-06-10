package com.bajaj.bfhl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.empty;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "app.user.full-name=john doe",
        "app.user.dob=17091999",
        "app.user.email=john@xyz.com",
        "app.user.roll-number=ABCD123"
})
@AutoConfigureMockMvc
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void processesExampleA() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType("application/json")
                        .content("""
                                {"data":["a","1","334","4","R","$"]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.user_id").value("john_doe_17091999"))
                .andExpect(jsonPath("$.email").value("john@xyz.com"))
                .andExpect(jsonPath("$.roll_number").value("ABCD123"))
                .andExpect(jsonPath("$.odd_numbers", contains("1")))
                .andExpect(jsonPath("$.even_numbers", contains("334", "4")))
                .andExpect(jsonPath("$.alphabets", contains("A", "R")))
                .andExpect(jsonPath("$.special_characters", contains("$")))
                .andExpect(jsonPath("$.sum").value("339"))
                .andExpect(jsonPath("$.concat_string").value("Ra"));
    }

    @Test
    void processesExampleB() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType("application/json")
                        .content("""
                                {"data":["2","a","y","4","&","-","*","5","92","b"]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.odd_numbers", contains("5")))
                .andExpect(jsonPath("$.even_numbers", contains("2", "4", "92")))
                .andExpect(jsonPath("$.alphabets", contains("A", "Y", "B")))
                .andExpect(jsonPath("$.special_characters", contains("&", "-", "*")))
                .andExpect(jsonPath("$.sum").value("103"))
                .andExpect(jsonPath("$.concat_string").value("ByA"));
    }

    @Test
    void processesExampleC() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType("application/json")
                        .content("""
                                {"data":["A","ABCD","DOE"]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.odd_numbers", empty()))
                .andExpect(jsonPath("$.even_numbers", empty()))
                .andExpect(jsonPath("$.alphabets", contains("A", "ABCD", "DOE")))
                .andExpect(jsonPath("$.special_characters", empty()))
                .andExpect(jsonPath("$.sum").value("0"))
                .andExpect(jsonPath("$.concat_string").value("EoDdCbAa"));
    }

    @Test
    void acceptsJsonNumbersAndReturnsNumberStrings() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType("application/json")
                        .content("""
                                {"data":[1,2,"x"]}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.odd_numbers", contains("1")))
                .andExpect(jsonPath("$.even_numbers", contains("2")))
                .andExpect(jsonPath("$.sum").value("3"));
    }

    @Test
    void rejectsMissingData() throws Exception {
        mockMvc.perform(post("/bfhl")
                        .contentType("application/json")
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false));
    }

    @Test
    void returnsHealth() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
