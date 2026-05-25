package com.REST;

import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Data_Iw3RG0Tc {

  public static void main(String[] args) throws Exception{
    String msv = "B22DCCN544";
    String qCode = "Iw3RG0Tc";
    String ip = "36.50.135.242";
    String getUrl = "http://" + ip + ":2230/api/rest/data?studentCode=" + URLEncoder.encode(msv, "UTF-8")
        + "&qCode=" + URLEncoder.encode(qCode, "UTF-8");
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
    HttpResponse<String> getResponse = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    String response = getResponse.body();
    System.out.println("Response: " + response);

    String requestId = response.split("\"requestId\"\\s*:\\s*\"")[1].split("\"")[0];
    String data = response.split("\"data\"\\s*:\\s*\\[")[1].split("\\]")[0];
    String[] a = data.split(",");
    int tong = 0;
    for (String x:a){
      tong += Integer.parseInt(x.trim());
    }
    System.out.println("tong: " + tong);
    String postUrl = "http://" + ip + ":2230/api/rest/data/submit";
    String json = """
        {"studentCode": "%s", "qCode": "%s", "requestId": "%s", "answer": "%s"} 
        """.formatted(msv, qCode, requestId, String.valueOf(tong));
    HttpRequest post = HttpRequest.newBuilder().uri(URI.create(postUrl)).POST(HttpRequest.BodyPublishers.ofString(json)).build();
    HttpResponse<String> postResponse = client.send(post, HttpResponse.BodyHandlers.ofString());
    System.out.println(postResponse.body());
  }

}
