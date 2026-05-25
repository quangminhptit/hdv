//package com.REST;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.google.api.Http;
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//
//class ProductData{
//  public String name;
//  public double price;
//  public double taxRate;
//  public double discount;
//}
//
//class ObjectResponse{
//  public String requestId;
//  public ProductData data;
//}
//
//class SubmitResquest{
//  public String studentCode;
//  public String qCode;
//  public String requestId;
//  public Answer answer;
//}
//
//class Answer{
//  public String name;
//  public double price;
//  public double taxRate;
//  public double discount;
//  public double finalPrice;
//}
//public class REST_Object_Ml7vE50X {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String qCode = "Ml7vE50X";
//    String ip = "36.50.135.242";
//    HttpClient client = HttpClient.newHttpClient();
//    String getUrl = "http://36.50.135.242:2230/api/rest/object?studentCode=" + msv + "&qCode="+qCode;
//    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> res = client.send(request, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(res.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    ProductData p = objectResponse.data;
//    double finalPrice = p.price * (1+p.taxRate/100)*(1-p.discount/100);
//    Answer ans = new Answer();
//    ans.name = p.name;
//    ans.price = p.price;
//    ans.taxRate = p.taxRate;
//    ans.discount = p.discount;
//    ans.finalPrice = finalPrice;
//    SubmitResquest submitResquest = new SubmitResquest();
//    submitResquest.studentCode = msv;
//    submitResquest.qCode = qCode;
//    submitResquest.requestId = objectResponse.requestId;
//    submitResquest.answer = ans;
//    String jsonBody = objectMapper.writeValueAsString(submitResquest);
//    System.out.println(jsonBody);
//    HttpRequest postRequest = HttpRequest.newBuilder().uri(URI.create("http://36.50.135.242:2230/api/rest/object/submit"))
//        .POST(HttpRequest.BodyPublishers.ofString(jsonBody)).build();
//    HttpResponse<String> response = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(response.body());
//  }
//
//}
