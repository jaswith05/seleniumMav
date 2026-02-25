package seleniumTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class FirstApiTest {

    @Test
    public void getSingle() {
       
        given().baseUri("https://dummyjson.com")
        .when().get("/products/1")
        .then().statusCode(200) 
            .log().all()     
            .body("title", equalTo("Essence Mascara Lash Princess")); 
    }
    
    @Test 
    public void GetALL() {
    	   given().baseUri("https://dummyjson.com")
           .when().get("/products")
           .then().statusCode(200) 
               .log().all()     
               .body("title", equalTo("Essence Mascara Lash Princess")); 
       }
    
    @Test
    public void CreateProd() {
    	HashMap<String, Object> map= new HashMap<>();
    	map.put("title", "jaswith's Laptop");
    	map.put("price", 999);
    	
    	given().baseUri("https://dummyjson.com")
    	.header("Content-Type","application/json")
    	.body(map)
    	
    	.when().post("/products/add")
    	.then()
    	.statusCode(201)
    	.log().all();
 
    }
    
    @Test
    public void UpdateProd() {
    	HashMap<String, Object> map= new HashMap<>();
    	map.put("title", "Updated Title");
    	
    	given().basePath("https://dummyjson.com")
    	.header("Content-Type","application/json")
    	.body(map)
    	.when()
    	.put("/products/1")
    	.then()
    	.statusCode(200)
    	.body("title",equalTo("Updated Title"));
    	
    	
    }
}