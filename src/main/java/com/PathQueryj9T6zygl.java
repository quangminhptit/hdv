package com;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class PathQueryj9T6zygl {
  public static void main(String[] args) throws Exception {
    String examIp = "36.50.135.242";
    String studentCode = "B22DCCN544"; // đổi thành mã SV của bạn
    String qCode = "j9T6zygl";

    // Phase 1
    String url1 = "http://" + examIp + ":2230/api/rest/path"
        + "?studentCode=" + encode(studentCode)
        + "&qCode=" + encode(qCode);

    String res1 = sendGet(url1);
    System.out.println("Phase 1 response: " + res1);

    // lấy requestId
    String requestId = extractString(res1, "requestId");

    // lấy invoiceId đầu tiên trong danh sách
    int invoiceId = extractFirstInvoiceId(res1);

    System.out.println("requestId = " + requestId);
    System.out.println("invoiceId = " + invoiceId);

    // Phase 2
    String url2 = "http://" + examIp + ":2230/api/rest/path/" + invoiceId
        + "?studentCode=" + encode(studentCode)
        + "&qCode=" + encode(qCode)
        + "&requestId=" + encode(requestId)
        + "&currency=USD";

    String res2 = sendGet(url2);
    System.out.println("Phase 2 response: " + res2);
  }

  private static String sendGet(String urlStr) throws Exception {
    HttpURLConnection conn =
        (HttpURLConnection) new URL(urlStr).openConnection();

    conn.setRequestMethod("GET");
    conn.setRequestProperty("Accept", "application/json");

    return readResponse(conn);
  }

  private static String readResponse(HttpURLConnection conn) throws Exception {
    InputStream is = conn.getResponseCode() >= 400
        ? conn.getErrorStream()
        : conn.getInputStream();

    BufferedReader br = new BufferedReader(
        new InputStreamReader(is, StandardCharsets.UTF_8)
    );

    StringBuilder sb = new StringBuilder();
    String line;

    while ((line = br.readLine()) != null) {
      sb.append(line);
    }

    return sb.toString();
  }

  private static String encode(String value) throws Exception {
    return URLEncoder.encode(value, "UTF-8");
  }

  private static String extractString(String json, String key) {
    String pattern = "\"" + key + "\"";
    int keyIndex = json.indexOf(pattern);

    int colonIndex = json.indexOf(":", keyIndex);
    int firstQuote = json.indexOf("\"", colonIndex + 1);
    int secondQuote = json.indexOf("\"", firstQuote + 1);

    return json.substring(firstQuote + 1, secondQuote);
  }

  private static int extractFirstInvoiceId(String json) {
    String pattern = "\"id\":";
    int idIndex = json.indexOf(pattern);

    int start = idIndex + pattern.length();
    int end = json.indexOf(",", start);

    String idStr = json.substring(start, end).trim();

    return Integer.parseInt(idStr);
  }

}
