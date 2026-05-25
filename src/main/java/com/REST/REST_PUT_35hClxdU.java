//package com.REST;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//
//class ObjectResponse{
//  public String requestId;
//  public Data data;
//
//}
//class Data{
//  public String id;
//  public String title;
//  public String status;
//}
//
//class ObjectSubmit{
//  public String studentCode;
//  public String qCode;
//  public Answer answer;
//
//  public ObjectSubmit(String studentCode, String qCode, Answer answer) {
//    this.studentCode = studentCode;
//    this.qCode = qCode;
//    this.answer = answer;
//  }
//}
//
//class Answer{
//  public String status;
//}
//public class REST_PUT_35hClxdU {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "35hClxdU";
//    HttpClient client = HttpClient.newHttpClient();
//    String getUrl = "http://" + ip + ":2230/api/rest/method?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> res = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    ObjectMapper objectMapper = new ObjectMapper();
//    System.out.println(res.body());
//    ObjectResponse objectResponse = objectMapper.readValue(res.body(), ObjectResponse.class);
//    Answer answer = new Answer();
//    answer.status = "done";
//    ObjectSubmit objectSubmit = new ObjectSubmit(msv, qCode, answer);
//    String json = objectMapper.writeValueAsString(objectSubmit);
//    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(URI.create("http://" + ip + ":2230/api/rest/method/" + objectResponse.requestId))
//        .PUT(HttpRequest.BodyPublishers.ofString(json)).build();
//    HttpResponse<String> httpResponse = client.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//  }
//
//}
