package com.REST;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Data_W0D6ik5H {
  public static void main(String[] args) throws Exception{
    String msv = "B22DCCN544";
    String qCode = "W0D6ik5H";
    String ip = "36.50.135.242";
    String getUrl = "http://" + ip + ":2230/api/rest/data?studentCode=" + URLEncoder.encode(msv, "UTF-8")
        + "&qCode=" + URLEncoder.encode(qCode, "UTF-8");
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
    HttpResponse<String> getResponse = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    String response = getResponse.body();
    System.out.println("Response: " + response);

    String requestId = response.split("\"requestId\"\\s*:\\s*\"")[1].split("\"")[0];
    String data = response.split("\"data\"\\s*:\\s*\\[")[1].split("\\]\\s*\\}")[0];
    String[] a = data.split("\\},\\{");
    double capturedTotal = 0;
    double refundedTotal = 0;
    int failedCount = 0;
    for (String x:a){
      String status = x.split("\"status\"\\s*:\\s*\"")[1].split("\"")[0];
      double amount = Double.parseDouble(x.split("\"amount\"\\s*:\\s*")[1].split(",")[0]);
      if (status.equals("REFUNDED")){
        refundedTotal += amount;
      }
      if (status.equals("CAPTURED")){
        capturedTotal += amount;
      }
      if (status.equals("FAILED")){
        failedCount++;
      }
    }
    System.out.println("refund: " + refundedTotal + "capture: " + capturedTotal + "fail: " + failedCount);
    String postUrl = "http://" + ip + ":2230/api/rest/data/submit";
    String json = """
                {"studentCode":"%s","qCode":"%s","requestId":"%s","answer":{"capturedTotal":%.2f,"refundedTotal":%.2f,"netTotal":%.2f,"failedCount":%d}}
                """.formatted(msv, qCode, requestId, capturedTotal, refundedTotal, capturedTotal-refundedTotal, failedCount);
    HttpRequest post = HttpRequest.newBuilder().uri(URI.create(postUrl)).POST(HttpRequest.BodyPublishers.ofString(json)).build();
    HttpResponse<String> postResponse = client.send(post, HttpResponse.BodyHandlers.ofString());
    System.out.println(postResponse.body());
  }
}
