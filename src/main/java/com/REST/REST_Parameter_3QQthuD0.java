//package com.REST;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.util.List;
//
//class ObjectResponse{
//  public String requestId;
//  public List<Product> data;
//}
//class Product{
//  public int id;
//  public String name;
//  public String priceVND;
//}
//public class REST_Parameter_3QQthuD0 {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "3QQthuD0";
//    String getUrl = "http://" + ip + ":2230/api/rest/path?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpClient client = HttpClient.newHttpClient();
//    HttpResponse<String> httpResponse = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(httpResponse.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(
//        URI.create("http://" + ip + ":2230/api/rest/path/" + objectResponse.data.getFirst().id + "?studentCode=" + msv + "&qCode=" + qCode + "&requestId=" + objectResponse.requestId + "&currency=USD")).GET().build();
//    HttpResponse<String> httpResponse1 = client.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse1.body());
//
//  }
//
//}
