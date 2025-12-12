/*.\mvnw -Dtest=StudentApiTests test */

package ch.tbz.m450.testing.tools;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentApiTests {

  @LocalServerPort int port;

  @BeforeAll
  static void configure() { RestAssured.basePath = "/students"; }

  @Test
  void getStudents_returnsSeededList() {
    given()
      .port(port)
    .when()
      .get()
    .then()
      .statusCode(200)
      .body("$", not(empty()))
      .body("[0].name", not(blankOrNullString()));
  }

  @Test
  void postStudent_createsEntry() {
    var payload = """
      { "name": "Test User", "email": "test.user@tbz.ch" }
      """;
    given()
      .port(port)
      .contentType("application/json")
      .body(payload)
    .when()
      .post()
    .then()
      .statusCode(anyOf(is(200), is(201)));
  }
}
