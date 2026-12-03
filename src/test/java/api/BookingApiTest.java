package api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class BookingApiTest {

    // For practical testing I used this documentation: https://restful-booker.herokuapp.com/apidoc/index.html
    @Test
    public void getOneBooking(){

        Response response =
                given()
                        .baseUri("https://restful-booker.herokuapp.com")
                        .when()
                        .get("/booking/3")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        response.prettyPrint();
    }

    @Test
    public void getAllBookings(){

        List<Integer> bookings = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        System.out.println(bookings);
    }

    @Test
    public void shouldcreateToken(){

        String token = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType(ContentType.JSON)
                .body("""
                    {
                    "username": "admin",
                    "password": "password123"
                    }
                     """)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");

        System.out.println("Token: " + token);
    }


        @Test
        public void updateBooking() {

            // 1. Получаем токен
            String token = given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .contentType(ContentType.JSON)
                    .body("""
                    {
                        "username": "admin",
                        "password": "password123"
                    }
                    """)
                    .when()
                    .post("/auth")
                    .then()
                    .statusCode(200)
                    .extract()
                    .path("token");


            // 2. Обновляем бронирование
            given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .contentType(ContentType.JSON)
                    .cookie("token", token)
                    .body("""
                    {
                        "firstname": "Test",
                        "lastname": "User",
                        "totalprice": 150,
                        "depositpaid": true,
                        "bookingdates": {
                            "checkin": "2026-12-03",
                            "checkout": "2026-12-10"
                        },
                        "additionalneeds": "Breakfast"
                    }
                    """)
                    .when()
                    .put("/booking/3")
                    .then()
                    .statusCode(200)
                    .log().all();
        }

}
