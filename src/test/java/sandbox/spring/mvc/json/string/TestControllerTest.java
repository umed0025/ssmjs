package sandbox.spring.mvc.json.string;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.filter.CharacterEncodingFilter;

@SpringJUnitWebConfig(WebConfig.class)
class TestControllerTest {

	private static final String REQUEST = "{\"name\":\"日本語\"}";
	private static final String JQUERY_JSON_ACCEPT = "application/json, text/javascript, */*; q=0.01";

	private MockMvc mvc;

	@BeforeEach
	void setUp(WebApplicationContext context) {
		mvc = MockMvcBuilders.webAppContextSetup(context)
				.addFilters(new CharacterEncodingFilter("UTF-8", true))
				.build();
	}

	@Test
	void ngはproducesがないため日本語が文字化けする() throws Exception {
		MockHttpServletResponse response = send("/test/ng", "*/*");

		assertEquals("text/plain;charset=ISO-8859-1", response.getContentType());
		assertEquals("{\"name\":\"???\"}", utf8Body(response));
	}

	@Test
	void ngもAcceptでJSONを求めると文字化けしない() throws Exception {
		assertEquals(REQUEST, utf8Body(send("/test/ng", JQUERY_JSON_ACCEPT)));
	}

	@Test
	void okはAcceptによらず日本語をそのまま返す() throws Exception {
		for (String accept : new String[] { "*/*", JQUERY_JSON_ACCEPT }) {
			MockHttpServletResponse response = send("/test/ok", accept);

			assertEquals("application/json;charset=UTF-8", response.getContentType(), accept);
			assertEquals(REQUEST, utf8Body(response), accept);
		}
	}

	private MockHttpServletResponse send(String path, String accept) throws Exception {
		MockHttpServletResponse response = mvc.perform(post(path)
				.contentType(MediaType.APPLICATION_JSON)
				.header("Accept", accept)
				.content(REQUEST.getBytes(StandardCharsets.UTF_8)))
				.andReturn().getResponse();
		assertEquals(200, response.getStatus());
		return response;
	}

	private static String utf8Body(MockHttpServletResponse response) {
		return new String(response.getContentAsByteArray(), StandardCharsets.UTF_8);
	}
}
