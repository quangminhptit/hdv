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
//}
//
//class Data{
//  public String accountId;
//  public String currentStatus;
//  public String PENDING_ACTIVATION;
//  public int riskLevel;
//  public boolean requiresAudit;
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
//  public String activatedBy;
//  public String auditNote;
//
//  public Answer(String status, String activatedBy, String auditNote) {
//    this.status = status;
//    this.activatedBy = activatedBy;
//    this.auditNote = auditNote;
//  }
//}
//public class REST_PUT_AkkSy1uK {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "AkkSy1uK";
//    String getUrl = "http://" + ip + ":2230/api/rest/method?studentCode=" + msv + "&qCode=" + qCode;
//    HttpClient httpClient = HttpClient.newHttpClient();
//    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> httpResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(httpResponse.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    Answer answer = new Answer("ACTIVE", msv, "manual-review-ok");
//    ObjectSubmit objectSubmit = new ObjectSubmit(msv, qCode, answer);
//    String json = objectMapper.writeValueAsString(objectSubmit);
//    String putUrl = "http://" + ip + ":2230/api/rest/method/" + objectResponse.requestId;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(putUrl)).PUT(HttpRequest.BodyPublishers.ofString(json)).build();
//    HttpResponse<String> httpResponse1 = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse1.body());
//  }
//
//}
