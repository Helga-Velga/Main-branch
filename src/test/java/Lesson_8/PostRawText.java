package Lesson_8;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PostRawText {
    @Test
    public void testPostRequest() {

        String requestBody = "This is expected to be sent back as part of response body.";

        Response response = RestAssured.given()
                .contentType(ContentType.TEXT)
                .body(requestBody)
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .extract()
                .response();

        System.out.println("Тело ответа:\n" + response.prettyPrint());

        assertEquals(200, response.getStatusCode(), "Status code должен быть 200");
        assertEquals(requestBody, response.path("data"), "data должен соответствовать телу запроса");
        assertEquals(true, response.path("args.isEmpty()"), "args должен быть пуст");
        assertEquals("https", response.getHeader("x-forwarded-proto"), "x-forwarded-proto должен быть https");
        assertEquals("postman-echo.com", response.getHeader("host"), "host должен быть postman-echo.com");
        String userAgent = response.path("headers.\"user-agent\"");  // Экранирование для дефиса
        assertTrue(userAgent.contains("PostmanRuntime"), "User-Agent должен содержать PostmanRuntime");
        assertEquals("https://postman-echo.com/post", response.path("url"), "URL должен совпадать");
    }
}