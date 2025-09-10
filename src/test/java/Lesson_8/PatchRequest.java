package Lesson_8;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatchRequest {

    @Test
    public void testPatchRequest() {

        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = RestAssured.given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .patch("https://postman-echo.com/patch")
                .then()
                .extract()
                .response();

        assertEquals(300, response.getStatusCode(), "Status code должен быть 200 OK"); //умышленно ожидаю 300
        assertEquals(requestBody, response.path("data"), "Значение 'data' в ответе должно совпадать с телом запроса");
        assertEquals(response.path("args.isEmpty()"), "'args' должен быть пустым");
        assertEquals("https", response.getHeader("x-forwarded-proto"), "Заголовок 'x-forwarded-proto' должен быть 'https'");
        assertEquals("postman-echo.com", response.getHeader("host"), "Заголовок 'host' должен быть 'postman-echo.com'");
        String userAgent = response.path("headers.'user-agent'");
        assertTrue(userAgent.contains("PostmanRuntime"), "User-Agent должен содержать 'PostmanRuntime'");
        assertEquals("https://postman-echo.com/patch", response.path("url"), "URL должен совпадать");
        assertNull(response.path("json"), "'json' должен быть null");
        assertTrue(response.path("files.isEmpty()"), "'files' должен быть пустым");
        assertTrue(response.path("form.isEmpty()"), "'form' должен быть пустым");
    }
}