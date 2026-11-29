package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserApiTest {

    //Get requests
    @Test
    public void getUsers(){
        Response response = given().baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .extract()
                .response();
        System.out.println(response.asPrettyString());

    }

//    @Test
//    public void checkFirstUser(){
//        getUsers();
//        Response response = (Response) given().baseUri("https://jsonplaceholder.typicode.com")
//                .when()
//                .get("/users")
//                .then()
//                .statusCode(200)
//                .body("name[0]", equalTo("Leanne Graham"));
//
//    }
//
//    //Post requests
//    @Test
//    public void shouldCreateUser(){
//        given().baseUri("https://jsonplaceholder.typicode.com").contentType("application/json")
//                .body("""
//                        {
//                        "userId": 1,
//                        "id": 1,
//                        "title": "QA testing",
//                        "body": "Ruslan tests"
//                        }
//                      """)
//                .when()
//                .post("/posts")
//                .then()
//                .statusCode(201)
////                .body("userId",equalTo(1))
//                .body("id",equalTo("1"))
//                .body("title",equalTo("QA testing"))
//                .body("body",equalTo("Ruslan tests"));
//
//    }


    @Test
    public void shouldCreatePet(){
        given().baseUri("https://petstore.swagger.io/v2").contentType("application/json")
                .body("""
                        {
                           "id": 2,
                           "category": {
                             "id": 3,
                             "name": "string"
                           },
                           "name": "QA_Ruslan",
                           "photoUrls": [
                             "string"
                           ],
                           "tags": [
                             {
                               "id": 1,
                               "name": "string"
                             }
                           ],
                           "status": "available"
                         }
                      """)
                .when()
                .post("/pet")
                .then()
                .statusCode(200) //Status code 200 due to specific Swagger settings :)
                .body("name",equalTo("QA_Ruslan"));

    }
}