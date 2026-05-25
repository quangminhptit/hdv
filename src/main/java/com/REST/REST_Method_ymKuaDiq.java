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
//class ObjectResponse{
//  public String requestId;
//  public Data data;
//}
//
//class Data{
//  public String ticketId;
//  public String status;
//  public String targetStatus;
//  public int version;
//  public String etag;
//}
//
//class Answer{
//  public String status;
//}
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
//public class REST_Method_ymKuaDiq {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "ymKuaDiq";
//    String getUrl = "http://" + ip + ":2230/api/rest/method?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpClient client = HttpClient.newHttpClient();
//    HttpResponse<String> res = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(res.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    Answer answer = new Answer();
//    answer.status = "RESOLVED";
//    ObjectSubmit objectSubmit = new ObjectSubmit(msv, qCode, answer);
//    String json = objectMapper.writeValueAsString(objectSubmit);
//    String putUrl = "http://" + ip + ":2230/api/rest/method/" + objectResponse.requestId;
//    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(URI.create(putUrl)).method("PATCH", HttpRequest.BodyPublishers.ofString(json))
//        .header("If-Match", objectResponse.data.etag).build();
//    HttpResponse<String> httpResponse = client.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//
//  }
//
//}
