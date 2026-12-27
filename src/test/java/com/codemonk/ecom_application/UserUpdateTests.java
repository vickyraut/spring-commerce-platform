package com.codemonk.ecom_application;

import com.codemonk.ecom_application.controller.UserController;
import com.codemonk.ecom_application.model.User;
import com.codemonk.ecom_application.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class UserUpdateTests {
    @Autowired UserController controller;
    @Autowired UserRepository repository;

    @Test
    @Transactional
    void bulkPostCreatesEachUserOnce() throws Exception {
        MockMvc mvc = MockMvcBuilders.standaloneSetup(controller).build();
        mvc.perform(post("/api/users/bulk").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        [{"firstName":"Tony","email":"tony@example.com"},
                         {"firstName":"Victor","email":"victor@example.com"}]
                        """)).andExpect(status().isCreated());

        var users = repository.findAll();
        assertEquals(1, users.stream().filter(u -> "tony@example.com".equals(u.getEmail())).count());
        assertEquals(1, users.stream().filter(u -> "victor@example.com".equals(u.getEmail())).count());
    }

    @Test
    @Transactional
    void postMapsUserWithAndWithoutAddress() throws Exception {
        MockMvc mvc = MockMvcBuilders.standaloneSetup(controller).build();
        mvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"firstName":"Sam","lastName":"Roy","email":"sam@example.com","phone":"123",
                         "address":{"street":"Main Road","city":"Pune","state":"Maharashtra",
                                    "country":"India","zip":"411001"}}
                        """)).andExpect(status().isOk());
        mvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"email":"other@example.com"}
                        """)).andExpect(status().isOk());

        var users = controller.getAllUsers().getBody();
        var sam = users.stream().filter(u -> "sam@example.com".equals(u.getEmail())).findFirst().orElseThrow();
        assertEquals("Sam", sam.getFirstName());
        assertEquals("Roy", sam.getLastName());
        assertEquals("123", sam.getPhone());
        assertEquals("Main Road", sam.getAddress().getStreet());
        assertEquals("Pune", sam.getAddress().getCity());
        assertEquals("Maharashtra", sam.getAddress().getState());
        assertEquals("India", sam.getAddress().getCountry());
        assertEquals("411001", sam.getAddress().getZip());
        var other = users.stream().filter(u -> "other@example.com".equals(u.getEmail())).findFirst().orElseThrow();
        assertNull(other.getAddress());
    }

    @Test
    void putCreatesThenUpdatesAddressAndPreservesOmittedFields() throws Exception {
        MockMvc mvc = MockMvcBuilders.standaloneSetup(controller).build();
        Long id = repository.save(new User()).getId();
        try {
            mvc.perform(put("/api/users/{id}", id).contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {"firstName":"Sam","address":{"city":"Pune","zip":"411001"}}
                            """)).andExpect(status().isOk());
            User first = repository.findById(id).orElseThrow();
            assertEquals("411001", first.getAddress().getZip());

            mvc.perform(put("/api/users/{id}", id).contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {"address":{"zip":"411002"}}
                            """)).andExpect(status().isOk());
            User updated = repository.findById(id).orElseThrow();
            assertEquals("Sam", updated.getFirstName());
            assertEquals(first.getAddress().getId(), updated.getAddress().getId());
            assertEquals("Pune", updated.getAddress().getCity());
            assertEquals("411002", updated.getAddress().getZip());
        } finally {
            repository.deleteById(id);
        }

        mvc.perform(put("/api/users/{id}", id).contentType(MediaType.APPLICATION_JSON)
                .content("{}")).andExpect(status().isNotFound());
    }
}
