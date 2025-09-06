package Lesson_8;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GetRequest {
    @Test
    public void testGetRequest() {

        Response response = RestAssured.given()
                .when()
                .get("https://postman-echo.com/get?foo1=bar1&foo2=bar2")
                .then()
                .extract()
                .response();

        System.out.println("Тело ответа:\n" + response.prettyPrint());


        assertEquals(200, response.getStatusCode(), "Status code должен быть 200");


        assertEquals("bar1", response.path("args.foo1"), "Значение foo1 должно быть bar1");
        assertEquals("bar2", response.path("args.foo2"), "Значение foo2 должно быть bar2");

        assertEquals("https", response.getHeader("x-forwarded-proto"), "x-forwarded-proto должен быть https");
        assertEquals("postman-echo.com", response.getHeader("host"), "host должен быть postman-echo.com");

        String userAgent = response.path("headers.\"user-agent\"");  // Экранирование для дефиса
        assertTrue(userAgent.contains("PostmanRuntime"), "User-Agent должен содержать PostmanRuntime");


        assertEquals("https://postman-echo.com/get?foo1=bar1&foo2=bar2", response.path("url"), "URL должен совпадать");
    }
}