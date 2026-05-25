package com;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class Main {

  public static void main(String[] args) throws Exception {

    String msv = "B22DCCN544";
    String qCode = "Iw3RG0Tc";
    String ip = "36.50.135.242";
    HttpClient client = HttpClient.newHttpClient();
    String getUrl =
        "http://" + ip + ":2230/api/rest/data" + "?studentCode=" + URLEncoder.encode(msv,
            StandardCharsets.UTF_8) + "&qCode=" + URLEncoder.encode(qCode, StandardCharsets.UTF_8);
    HttpRequest getRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
    HttpResponse<String> getResponse = client.send(getRequest,
        HttpResponse.BodyHandlers.ofString());
    String response = getResponse.body();
    System.out.println(response);
    String requestId = response.split("\"requestId\"\\s*:\\s*\"")[1].split("\"")[0];
    String data = response.split("\"data\"\\s*:\\s*\\[")[1].split("\\]")[0];
    String[] arr = data.split(",");
    int sum = 0;
    for (String x : arr) {
      sum += Integer.parseInt(x.trim());
    }
    System.out.println("sum = " + sum);
    String postUrl = "http://" + ip + ":2230/api/rest/data/submit";
    String json = """
        {
            "studentCode":"%s",
            "qCode":"%s",
            "requestId":"%s",
            "answer":%d
        }
        """.formatted(msv, qCode, requestId, sum);
    HttpRequest postRequest = HttpRequest.newBuilder().uri(URI.create(postUrl)).POST(HttpRequest.BodyPublishers.ofString(json))
        .build();
    HttpResponse<String> postResponse = client.send(postRequest,
        HttpResponse.BodyHandlers.ofString());

    System.out.println(postResponse.body());
  }
}