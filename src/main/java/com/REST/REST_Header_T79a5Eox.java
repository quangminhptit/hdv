//package com.REST;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.nio.charset.StandardCharsets;
//import java.security.NoSuchAlgorithmException;
//import java.util.List;
//import javax.crypto.Mac;
//import javax.crypto.spec.SecretKeySpec;
//import org.apache.commons.codec.digest.HmacUtils;
//
//class ObjectResponse{
//  public String requestId;
//  public Data data;
//}
//class Data{
//  public String nonce;
//  public String signingKey;
//  public List<String> events;
//
//}
//
//class Submit{
//  public String studentCode;
//  public String qCode;
//  public String requestId;
//
//  public Submit(String studentCode, String qCode, String requestId) {
//    this.studentCode = studentCode;
//    this.qCode = qCode;
//    this.requestId = requestId;
//  }
//}
//public class REST_Header_T79a5Eox {
//
//  public static void main(String[] args) throws Exception {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "T79a5Eox";
//    HttpClient httpClient = HttpClient.newHttpClient();
//    String getUrl = "http://" + ip + ":2230/api/rest/header?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(httpResponse.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ObjectResponse objectResponse = objectMapper.readValue(httpResponse.body(), ObjectResponse.class);
//    System.out.println(objectResponse);
//    String payload = objectResponse.data.nonce + ":" + String.join("|", objectResponse.data.events) + ":" + msv;
//    Submit submit = new Submit(msv, qCode, objectResponse.requestId);
//    String json = objectMapper.writeValueAsString(submit);
//    String signature = solve(objectResponse.data.signingKey, payload);
//    System.out.println(signature);
//    HttpRequest httpRequest1 = HttpRequest.newBuilder()
//        .uri(URI.create("http://" + ip + ":2230/api/rest/header/submit"))
//        .POST(HttpRequest.BodyPublishers.ofString(json))
//        .setHeader("X-Signature", signature).build();
//    HttpResponse<String> res = httpClient.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res.body());
//
//  }
//
//  public static String solve(String key, String payload) throws Exception {
//    Mac mac = Mac.getInstance("HmacSHA256");
//    SecretKeySpec keySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
//    mac.init(keySpec);
//    byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
//    StringBuilder ans = new StringBuilder();
//    for (byte b:hash){
//      ans.append(String.format("%02x", b));
//    }
//    return ans.toString();
//  }
//}
