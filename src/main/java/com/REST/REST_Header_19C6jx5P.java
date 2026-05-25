//package com.REST;
//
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
//public class REST_Header_19C6jx5P {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String qCode = "19C6jx5P";
//    String ip = "36.50.135.242";
//    String getUrl = "http://" + ip + ":2230/api/rest/header?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpClient client = HttpClient.newHttpClient();
//    HttpResponse<String> httpResponse = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//    String checkSum = httpResponse.headers().firstValue("X-Checksum").get().toString();
//    System.out.println(checkSum);
//    String res = httpResponse.body();
//    String requestId = res.split("\"requestId\":\"")[1].split("\"")[0];
//    String postUrl = "http://" + ip + ":2230/api/rest/header/submit";
//    String json = """
//        {"studentCode":"%s", "qCode":"%s","requestId":"%s"}
//        """.formatted(msv, qCode, requestId);
//    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(URI.create(postUrl)).POST(HttpRequest.BodyPublishers.ofString(json))
//        .header("X-Checksum", checkSum).build();
//    HttpResponse<String> httpResponse1 = client.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse1.body());
//  }
//
//}
