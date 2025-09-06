package Lesson_8;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.testng.AssertJUnit.assertEquals;

public class GetRequestWoops {

    @Test
    public void testGetRequestWithQueryParams() {
        Response response = RestAssured
                .given()
                .when()
                .get("https://postman-echo.com/get?foo1=bar1&foo2=bar2")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Тело ответа:\n" + response.prettyPrint());

        String foo1 = response.path("args.foo1");
        String foo2 = response.path("args.foo2");

        assertEquals("bar1", foo1, "foo1 не соответствует ожидаемому значению");
        assertEquals("bar2", foo2, "foo2 не соответствует ожидаемому значению");
    }
}