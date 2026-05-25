package com.REST;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;

public class Character_Amkl3AUE {

  public static void main(String[] args) throws Exception {
    String msv = "B22DCCN544";
    String ip = "36.50.135.242";
    String qCode = "Amkl3AUE";
    String getUrl = "http://" + ip + ":2230/api/rest/character?studentCode="
        + URLEncoder.encode(msv, "UTF-8")
        + "&qCode=" + URLEncoder.encode(qCode, "UTF-8");
    HttpClient httpClient = HttpClient.newHttpClient();
    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
    HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    System.out.println("Response: " + httpResponse.body());
    String res = httpResponse.body();
    String requestId = res.split("\"requestId\":\"")[1].split("\"")[0];
    String data = res.split("\"data\":\"")[1].split("\"")[0];
    String[] a = data.split("\\s+");
    Arrays.sort(a);
    StringBuilder sb = new StringBuilder();
    for (String x:a){
      sb.append(x).append(" ");
    }
    String req = """
        {"studentCode":"%s","qCode":"%s","requestId":"%s","answer":"%s"}
        """.formatted(msv, qCode, requestId, sb.toString().trim());
    String urlPost = "http://" + ip + ":2230/api/rest/character/submit";
    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(URI.create(urlPost)).POST(HttpRequest.BodyPublishers.ofString(req)).build();
    HttpResponse<String> res1 = httpClient.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
    System.out.println("res1: " + res1.body());
  }

}
