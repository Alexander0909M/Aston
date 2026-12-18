package Lesson_2_8;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class GetRequestTest {

    private final String baseUrl = "https://postman-echo.com";

    @Test
    public void testGetRequest() {

        RestAssured.given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get(baseUrl + "/get")
                .then()
                .log().all()
                .statusCode(200)
                .body("args.foo1", Matchers.equalTo("bar1"))
                .body("args.foo2", Matchers.equalTo("bar2"))
                .body("headers.host",
                        Matchers.equalTo("postman-echo.com"))
                .body("headers.'accept-encoding'",
                        Matchers.equalTo("gzip, br"))
                .body("headers.'user-agent'",
                        Matchers.equalTo("Apache-HttpClient/4.5.13 (Java/11.0.33.1)"))
                .body("headers.accept",
                        Matchers.equalTo("*/*"))
                .body("headers.'x-forwarded-proto'",
                        Matchers.equalTo("https"))
                .body("url", Matchers.equalTo(
                        baseUrl + "/get?foo1=bar1&foo2=bar2"
                ));
    }
}