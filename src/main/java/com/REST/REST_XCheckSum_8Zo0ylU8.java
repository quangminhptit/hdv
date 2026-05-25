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
//  public List<String> data;
//}
//
//class ObjectSubmit{
//  public String studentCode;
//  public String qCode;
//  public String requestId;
//
//  public ObjectSubmit(String studentCode, String qCode, String requestId) {
//    this.studentCode = studentCode;
//    this.qCode = qCode;
//    this.requestId = requestId;
//  }
//}
//public class REST_XCheckSum_8Zo0ylU8 {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String qCode = "8Zo0ylU8";
//    String ip = "36.50.135.242";
//    String getUrl = "http://" + ip + ":2230/api/rest/header?studentCode=" + msv + "&qCode=" + qCode;
//    HttpClient httpClient = HttpClient.newHttpClient();
//    HttpRequest req = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> response = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
//    System.out.println(response.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(response.body(), ObjectResponse.class);
//    String checkSum = response.headers().firstValue("X-Checksum").get().toString();
//    System.out.println(checkSum);
//    ObjectSubmit objectSubmit = new ObjectSubmit(msv, qCode, objectResponse.requestId);
//    String json = objectMapper.writeValueAsString(objectSubmit);
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create("http://" + ip + ":2230/api/rest/header/submit"))
//        .POST(HttpRequest.BodyPublishers.ofString(json))
//        .header("X-Checksum", checkSum)
//        .build();
//    HttpResponse<String> response1 = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(response1.body());
//  }
//
//}
