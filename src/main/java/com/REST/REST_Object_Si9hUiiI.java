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
//class ResponseData{
//  public String requestId;
//  public VanChuyen data;
//}
//
//class VanChuyen{
//  public String orderId;
//  public double weightKg;
//  public int maxEtaDays;
//  public List<Quote> quotes;
//}
//
//class Quote{
//  public String carrier;
//  public double baseFee;
//  public double perKgFee;
//  public int etaDays;
//  public double reliability;
//}
//
//class Answer{
//  public String carrier;
//  public double totalFee;
//  public int etaDays;
//
//  public Answer(String carrier, double totalFee, int etaDays) {
//    this.carrier = carrier;
//    this.totalFee = totalFee;
//    this.etaDays = etaDays;
//  }
//}
//
//class SubmitRequest{
//  public String studentCode;
//  public String qCode;
//  public String requestId;
//  public Answer answer;
//
//  public SubmitRequest(String studentCode, String qCode, String requestId, Answer answer) {
//    this.studentCode = studentCode;
//    this.qCode = qCode;
//    this.requestId = requestId;
//    this.answer = answer;
//  }
//}
//
//public class REST_Object_Si9hUiiI {
//
//  public static void main(String[] args) throws IOException, InterruptedException {
//    String msv = "B22DCCN544";
//    String ip = "36.50.135.242";
//    String qCode = "Si9hUiiI";
//    HttpClient client = HttpClient.newHttpClient();
//    String getUrl = "http://" + ip + ":2230/api/rest/object?studentCode=" + msv + "&qCode=" + qCode;
//    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
//    HttpResponse<String> res = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res);
//    System.out.println(res.body());
//    ObjectMapper objectMapper = new ObjectMapper();
//    ResponseData responseData = objectMapper.readValue(res.body(), ResponseData.class);
//    VanChuyen vc = responseData.data;
//    Answer ans = null;
//    double totalFeeMax = 10000000.0;
//    double reliabilityMin = -1;
//    for (Quote quote:vc.quotes){
//      if (quote.etaDays<= vc.maxEtaDays){
//        double totalFee = quote.baseFee + vc.weightKg*quote.perKgFee;
//        if (totalFee<totalFeeMax || totalFee == totalFeeMax && quote.reliability>reliabilityMin){
//          totalFeeMax = totalFee;
//          reliabilityMin = quote.reliability;
//          ans = new Answer(quote.carrier, totalFee, quote.etaDays);
//        }
//      }
//    }
//    SubmitRequest sub = new SubmitRequest(msv, qCode, responseData.requestId, ans);
//    String jsonBody = objectMapper.writeValueAsString(sub);
//    HttpRequest req = HttpRequest.newBuilder().uri(URI.create("http://" + ip + ":2230/api/rest/object/submit")).POST(HttpRequest.BodyPublishers.ofString(jsonBody)).build();
//    HttpResponse<String> res1 = client.send(req, HttpResponse.BodyHandlers.ofString());
//    System.out.println(res1.body());
//  }
//
//
//}
