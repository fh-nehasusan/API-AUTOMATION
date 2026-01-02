import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import static io.restassured.RestAssured.given;

public class Common {
    public static Response sendRequest(
            String method,
            String endpoint,
            Map<String, Object> headers,
            Map<String, Object> queryParams,
            String body
    ){
        RequestSpecification request = RestAssured.given();

        request.headers(headers);
        request.queryParams(queryParams);
        request.body(body);

        return switch (method.toUpperCase()) {
            case "GET" -> request.get(endpoint);
            case "POST" -> request.post(endpoint);
            case "PUT" -> request.put(endpoint);
            case "DELETE" -> request.delete(endpoint);
            default -> throw new IllegalArgumentException("Invalid method");
        };

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String,Object> headers = new HashMap<>();
        Map<String,Object> queryParams = new HashMap<>();

        System.out.println("Enter endpoint BaseURI+Basepath");
        String endpoint = scanner.nextLine().trim();
        System.out.println("Enter headers");
        System.out.println("Type '1234' if no more headers");
        while(true){
            String headerkey = scanner.nextLine();
            String headervalue = scanner.nextLine();
            if(headerkey.equals("1234")){
                break;
            }
            headers.put(headerkey, headervalue);
        }
        System.out.println("Enter query parameters");
        System.out.println("Type '123' if no more query parameters");
        while(true){
            String queryparameter = scanner.nextLine();
            String queryparametervalue = scanner.nextLine();
            if(queryparameter.equals("123")){
                break;
            }
            queryParams.put(queryparameter, queryparametervalue);
        }

        System.out.println("enter request body");
        String body = scanner.nextLine();
        if(body.equals("123")){
            body="";
        }

        System.out.println("enter method POST/GET/PUT/DELETE");
        String method = scanner.nextLine();


        Response response = sendRequest(method,endpoint,headers,queryParams,body);
        System.out.println(response.getBody().prettyPrint());
    }
}
