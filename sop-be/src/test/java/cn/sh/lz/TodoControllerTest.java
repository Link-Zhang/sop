package cn.sh.lz;

import cn.sh.lz.repository.TodoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("test")
@SpringBootTest
public class TodoControllerTest {
    private static final String BASE = "/api/todos";

    private static final Pattern ID_V7 = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-7[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}");

    private static final MediaType JSON = MediaType.APPLICATION_JSON;

    private static final Pattern LOCATION_V7 = Pattern.compile(".*" + BASE + "/" + ID_V7.pattern());

    private static final Pattern UTC = Pattern.compile("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}(?:\\.[0-9]{1,6})?Z");

    @Value("${spring.datasource.url}")
    private String jdbcUrl;

    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private WebApplicationContext wac;

    @BeforeEach
    void setUp() {
        assertThat(jdbcUrl).as("test must connect to *_test db, current: %s", jdbcUrl).endsWith("_test");
        this.mockMvc = MockMvcBuilders.webAppContextSetup(wac).defaultResponseCharacterEncoding(StandardCharsets.UTF_8).build();
        this.todoRepository.deleteAll();
    }

    @DisplayName("Create")
    @Nested
    class Create {
        @DisplayName("201")
        @Test
        void create_201() throws Exception {
            mockMvc.perform(post(BASE).contentType(JSON).content(body("A", null))).andExpect(status().isCreated()).andExpect(header().string("Location", matchesPattern(LOCATION_V7))).andExpect(jsonPath("$.id", matchesPattern(ID_V7))).andExpect(jsonPath("$.content", is("A"))).andExpect(jsonPath("$.done", is(false))).andExpect(jsonPath("$.createdAt", matchesPattern(UTC)));
        }

        @DisplayName("400")
        @Test
        void create_400() throws Exception {
            mockMvc.perform(post(BASE).contentType(JSON).content(body("   ", null))).andExpect(status().isBadRequest());
        }
    }

    @DisplayName("Read")
    @Nested
    class Read {
        @DisplayName("200 data")
        @Test
        void read_200() throws Exception {
            createAndGetId("A", null);
            createAndGetId("B", true);
            mockMvc.perform(get(BASE)).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(2))).andExpect(jsonPath("$[*].content", containsInAnyOrder("A", "B"))).andExpect(jsonPath("$[*].done", containsInAnyOrder(false, true))).andExpect(jsonPath("$[*].createdAt", hasSize(2))).andExpect(jsonPath("$[*].createdAt", everyItem(matchesPattern(UTC))));
        }

        @DisplayName("200 empty")
        @Test
        void read_200_empty() throws Exception {
            mockMvc.perform(get(BASE)).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(0)));
        }

        @DisplayName("id 200")
        @Test
        void read_id_200() throws Exception {
            String id = createAndGetId("A", true);
            mockMvc.perform(get(BASE + "/{id}", id)).andExpect(status().isOk()).andExpect(jsonPath("$.id", is(id))).andExpect(jsonPath("$.content", is("A"))).andExpect(jsonPath("$.done", is(true))).andExpect(jsonPath("$.createdAt", matchesPattern(UTC)));
        }

        @DisplayName("id 404")
        @Test
        void read_id_404() throws Exception {
            mockMvc.perform(get(BASE + "/{id}", UUID.randomUUID())).andExpect(status().isNotFound());
        }
    }

    @DisplayName("Update")
    @Nested
    class Update {
        @DisplayName("200")
        @Test
        void update_200() throws Exception {
            String id = createAndGetId("A", null);
            mockMvc.perform(patch(BASE + "/{id}", id).contentType(JSON).content(body("B", true))).andExpect(status().isOk()).andExpect(jsonPath("$.id", is(id))).andExpect(jsonPath("$.content", is("B"))).andExpect(jsonPath("$.done", is(true))).andExpect(jsonPath("$.createdAt", matchesPattern(UTC)));
        }

        @DisplayName("400")
        @Test
        void update_400() throws Exception {
            mockMvc.perform(patch(BASE + "/{id}", UUID.randomUUID()).contentType(JSON).content(body("   ", null))).andExpect(status().isBadRequest());
        }

        @DisplayName("404")
        @Test
        void update_404() throws Exception {
            mockMvc.perform(patch(BASE + "/{id}", UUID.randomUUID()).contentType(JSON).content(body("A", true))).andExpect(status().isNotFound());
        }
    }

    @DisplayName("Delete")
    @Nested
    class Delete {
        @DisplayName("204")
        @Test
        void delete_204() throws Exception {
            String id = createAndGetId("A", null);
            mockMvc.perform(delete(BASE + "/{id}", id)).andExpect(status().isNoContent());
            assertThat(todoRepository.existsById(UUID.fromString(id))).isFalse();
        }

        @DisplayName("404")
        @Test
        void delete_404() throws Exception {
            mockMvc.perform(delete(BASE + "/{id}", UUID.randomUUID())).andExpect(status().isNotFound());
        }
    }

    private String body(String content, Boolean done) throws Exception {
        Map<String, Object> map = new HashMap<>();
        if (content != null) map.put("content", content);
        if (done != null) map.put("done", done);
        return objectMapper.writeValueAsString(map);
    }

    private String createAndGetId(String content, Boolean done) throws Exception {
        String location = Objects.requireNonNull(mockMvc.perform(post(BASE).contentType(JSON).content(body(content, done))).andExpect(status().isCreated()).andReturn().getResponse().getHeader("Location"), "Location header missing");
        return location.substring(location.lastIndexOf('/') + 1);
    }
}
