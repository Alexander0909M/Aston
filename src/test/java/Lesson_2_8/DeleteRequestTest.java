package Lesson_2_8;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class DeleteRequestTest {

    private final String baseUrl = "https://postman-echo.com";

    @Test
    public void testDeleteRequest() {

        RestAssured.given()
                .when()
                .delete(baseUrl + "/delete")
                .then()
                .log().all()
                .statusCode(200)
                .body("args", Matchers.anEmptyMap())
                .body("data", Matchers.anEmptyMap())
                .body("files", Matchers.anEmptyMap())
                .body("form", Matchers.anEmptyMap())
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
                .body("headers.'content-type'",
                        Matchers.equalTo("application/json"))
                .body("json", Matchers.nullValue())
                .body("url", Matchers.equalTo(baseUrl + "/delete"));
    }
}