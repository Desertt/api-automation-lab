
package lab.api.automation;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetPostTest {

    @Test
    void shouldGetPostSuccessfully() {

        given()
            .baseUri("https://jsonplaceholder.typicode.com")

        .when()
            .get("/posts/1")

        .then()
            .log().ifValidationFails()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", not(isEmptyOrNullString()));
    }
}
