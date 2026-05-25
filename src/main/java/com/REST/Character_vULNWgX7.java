package com.REST;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Character_vULNWgX7 {

  public static void main(String[] args) throws Exception{
    String msv = "B22DCCN544";
    String ip = "36.50.135.242";
    String qCode = "vULNWgX7";
    HttpClient httpClient = HttpClient.newHttpClient();
    String getUrl = "http://" + ip + ":2230/api/rest/character?studentCode="
        + URLEncoder.encode(msv, "UTF-8")
        + "&qCode=" + URLEncoder.encode(qCode, "UTF-8");
    HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(getUrl)).GET().build();
    HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    String res = httpResponse.body();
    System.out.println("res: "+ res);
    String requestId = res.split("\"requestId\":\"")[1].split("\"")[0];
    String data = res.split("\"data\":\"")[1].split("\"")[0];
    String[] a = data.split("\\|\\|");
    StringBuilder ans = new StringBuilder();
    for (String x:a){
      String[] tmp = x.split("\\s+");
      boolean is = true;
      for (String tmp1:tmp){
        if (is){
          ans.append(tmp1).append(" ");
          is = false;
          continue;
        }
        if (tmp1.startsWith("user=")){
          ans.append("user=[EMAIL] ");
        } else
        if (tmp1.startsWith("phone=")){
          ans.append("phone=[PHONE] ");
        } else
        if (tmp1.startsWith("token=")){
          ans.append("token=[TOKEN] ");
        } else{
          ans.append(tmp1).append("||");
        }
      }
    }
    ans.delete(ans.length()-2, ans.length());
    System.out.println("ans: " + ans.toString());
    String req = """
        {"studentCode":"%s","qCode":"%s","requestId":"%s","answer":"%s"}, 
        """.formatted(msv, qCode, requestId, ans.toString());
    HttpRequest httpRequest1 = HttpRequest.newBuilder().uri(URI.create("http://"+ip+":2230/api/rest/character/submit")).POST(HttpRequest.BodyPublishers.ofString(req)).build();
    HttpResponse<String> httpResponse1 = httpClient.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
    System.out.println("Response: " + httpResponse1.body());
  }
}
