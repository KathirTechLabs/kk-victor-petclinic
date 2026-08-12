package victor.training.petclinic.rest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import io.zonky.test.db.AutoConfigureEmbeddedDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import victor.training.petclinic.domain.Owner;
import victor.training.petclinic.repository.OwnerRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
@AutoConfigureEmbeddedDatabase(provider = AutoConfigureEmbeddedDatabase.DatabaseProvider.ZONKY)
@AutoConfigureMockMvc
@WithMockUser(roles = "OWNER_ADMIN")
@Transactional
public class OwnerPaginationTest {

    private static final String PREFIX = "Zzpag";

    @Autowired
    MockMvc mockMvc;

    @Autowired
    OwnerRepository ownerRepository;

    @BeforeEach
    void before() {
        // 12 owners with a unique last-name prefix, isolated from seed data
        for (int i = 0; i < 12; i++) {
            Owner owner = new Owner()
                    .setFirstName("First" + i)
                    .setLastName(PREFIX + String.format("%02d", i))
                    .setAddress("Addr " + i)
                    .setCity("City" + String.format("%02d", (11 - i)))
                    .setTelephone("100000000" + (i % 10));
            ownerRepository.save(owner);
        }
    }

    @Test
    void returnsFirstPageWithRequestedSizeAndTotals() throws Exception {
        mockMvc.perform(get("/api/owners/paged")
                .param("lastName", PREFIX)
                .param("page", "0")
                .param("size", "5")
                .param("sort", "lastName,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(5))
                .andExpect(jsonPath("$.totalElements").value(12))
                .andExpect(jsonPath("$.totalPages").value(3))
                .andExpect(jsonPath("$.number").value(0))
                .andExpect(jsonPath("$.size").value(5))
                .andExpect(jsonPath("$.content[0].lastName").value(PREFIX + "00"))
                .andExpect(jsonPath("$.content[4].lastName").value(PREFIX + "04"));
    }

    @Test
    void returnsLastPartialPage() throws Exception {
        mockMvc.perform(get("/api/owners/paged")
                .param("lastName", PREFIX)
                .param("page", "2")
                .param("size", "5")
                .param("sort", "lastName,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.number").value(2))
                .andExpect(jsonPath("$.content[0].lastName").value(PREFIX + "10"));
    }

    @Test
    void sortsByCityDescending() throws Exception {
        // City00 corresponds to the last inserted owner; descending puts it first
        mockMvc.perform(get("/api/owners/paged")
                .param("lastName", PREFIX)
                .param("page", "0")
                .param("size", "20")
                .param("sort", "city,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(12))
                .andExpect(jsonPath("$.content[0].city").value("City11"))
                .andExpect(jsonPath("$.content[11].city").value("City00"));
    }

    @Test
    void defaultsToSizeFiveSortedByLastName() throws Exception {
        mockMvc.perform(get("/api/owners/paged")
                .param("lastName", PREFIX))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size").value(5))
                .andExpect(jsonPath("$.content.length()").value(5))
                .andExpect(jsonPath("$.content[0].lastName").value(PREFIX + "00"));
    }
}
