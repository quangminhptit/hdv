//package com.REST;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.util.Comparator;
//import java.util.List;
//
//class ObjectResponse{
//  public String requestId;
//  public List<Data> data;
//}
//class Data{
//  public String customerId;
//  public String status;
//  public int page;
//  public int overdueAmount;
//
//  public Data() {
//  }
//
//  public Data(String customerId, String status, int page, int overdueAmount) {
//    this.customerId = customerId;
//    this.status = status;
//    this.page = page;
//    this.overdueAmount = overdueAmount;
//  }
//}
//public class REST_Path_Xdjz9RnQ {
//
//  public static void main(String[] args) throws Exception{
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "Xdjz9RnQ";
//    HttpClient client = HttpClient.newHttpClient();
//    String getUrl = "http://" + ip + ":2230/api/rest/path?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> res = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(res.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    Data ans = objectResponse.data.stream().filter(v -> "OVERDUE".equals(v.status)).max(
//        Comparator.comparingInt(v -> v.overdueAmount)).orElseThrow();
//    String get = "http://" + ip + ":2230/api/rest/path/" + ans.customerId + "?studentCode=" + msv + "&qCode=" + qCode+ "&requestId=" + objectResponse.requestId+ "&status=OVERDUE&page=" + ans.page;
//    HttpRequest request = HttpRequest.newBuilder().uri(URI.create(get)).GET().build();
//    HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//  }
//}
