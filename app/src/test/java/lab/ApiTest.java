package lab;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class ApiTest {
    private final String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:8080");

    @Test
    public void healthIsUp() {
        given().baseUri(baseUrl).when().get("/health")
                .then().statusCode(200).body("status", equalTo("UP"));
    }

    @Test
    public void unknownPathReturns404() {
        given().baseUri(baseUrl).when().get("/nope").then().statusCode(404);
    }

    @Test
    public void versionIsReturned() {
        given().baseUri(baseUrl).when().get("/version")
            .then().statusCode(200).body("version", equalTo("1.0.0"));
}
}
