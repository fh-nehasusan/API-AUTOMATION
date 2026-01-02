import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;


public  class OfferBanner {
    public static void main(String[] args) {
        String post = PostOffervalue();
        getOffervalue();
        deleteoffer(post);
        putoffer(post);


    }

    public static void getOffervalue() {
        Response response =
                given().
                        baseUri("https://myt-sit.fhcdn.dev").
                        basePath("api/offers").
                        accept(ContentType.JSON).
                        contentType(ContentType.JSON).
                        queryParam("api_token", "620b5467284f7625f5caa3852e3d9214").
                        queryParam("page", "1").
                        queryParam("limit", "10").
                        when().
                        get();
        System.out.println(response.getStatusCode());
        response.getBody().asString();
        response.prettyPrint();
    }

    public static String PostOffervalue() {
        String requestbody = """
                {"title":"Desserts\\t",
                "description":"Enjoy 20% OFF On All Online Orders\\t",
                "terms":"T & C Apply\\t",
                "start_date":"2026-01-02",
                "end_date":"2026-02-01",
                "links":"order_takeaway.php?category=0",
                "id":0,
                "status":1,
                "display_in":"WEB",
                "api_token":"620b5467284f7625f5caa3852e3d9214",
                "template_id":461}
                """;
        Response response =
                given().
                        baseUri("https://myt-sit.fhcdn.dev").
                        basePath("/api/offer/banner").
                        header("Content-Type", "application/json").
                        body(requestbody).
                        when().
                        post();
        System.out.println(response.getStatusCode());
        response.prettyPrint();
        String resourceid = response.jsonPath().getString("resource_id");
        return resourceid;
    }
    public static void deleteoffer(String resourceid) {
        Response response =
                given().
                        baseUri("https://myt-sit.fhcdn.dev").
                        basePath("/api/offers/" + resourceid).
                        queryParam("api_token", "620b5467284f7625f5caa3852e3d9214").
                        when().
                        delete();
        System.out.println(response.getStatusCode());
        response.prettyPrint();
    }

    public static void putoffer(String resourceid) {
        String requestbody = """
               {"title":"Desserts",
               "description":"Enjoy 20% OFF On All Online Orders",
               "terms":"T & C Apply",
               "start_date":"2026-01-02",
               "end_date":"2026-02-01",
               "links":"order_takeaway.php?category=0",
               "id":71852,
               "status":1,
               "display_in":"WEB",
               "api_token":"620b5467284f7625f5caa3852e3d9214",
               "template_id":460}
               """;
        Response response =
                given().
                        baseUri("https://myt-sit.fhcdn.dev").
                        basePath("/api/offer/banner/" + resourceid).
                        header("content-type", "application/json").
//                        header("laravel_token","eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOjg5NTUzMjIsImNzcmYiOm51bGwsImV4cGlyeSI6MTc2NzMzNDM5NX0.Jy5qTWBwUCJpgnS0CnZuGkpu7T1NRa47XI4uicjRV-M").
                        body(requestbody).
                        when().
                        put();
        System.out.println(response.getStatusCode());
        response.prettyPrint();
    }
}

