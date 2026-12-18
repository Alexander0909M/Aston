package Lesson_2_8;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

public class PostFormDataTest {

    private final String baseUrl = "https://postman-echo.com";

    @Test
    public void testPostFormData() {

        RestAssured.given()
                .multiPart("foo1", "bar1")
                .multiPart("foo2", "bar2")
                .when()
                .post(baseUrl + "/post")
                .then()
                .log().all()
                .statusCode(200)
                .body("args", Matchers.anEmptyMap())
                .body("data", Matchers.anEmptyMap())
                .body("files", Matchers.anEmptyMap())
                .body("form.foo1", Matchers.equalTo("bar1"))
                .body("form.foo2", Matchers.equalTo("bar2"))
                .body("headers.host",
                        Matchers.equalTo("postman-echo.com"))
                .body("headers.'accept-encoding'",
                        Matchers.equalTo("gzip, br"))
                .body("headers.'user-agent'",
                        Matchers.equalTo("Apache-HttpClient/4.5.13 (Java/11.0.33.1)"))
                .body("headers.'content-type'",
                        Matchers.startsWith("multipart/form-data; boundary="))
                .body("headers.accept",
                        Matchers.equalTo("*/*"))
                .body("headers.'x-forwarded-proto'",
                        Matchers.equalTo("https"))
                .body("headers.'content-length'",
                        Matchers.matchesPattern("[1-9][0-9]*"))
                .body("json", Matchers.nullValue())
                .body("url", Matchers.equalTo(baseUrl + "/post"));
    }
}