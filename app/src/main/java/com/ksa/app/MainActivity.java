package com.ksa.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
public class MainActivity extends Activity {
  WebView web;
  protected void onCreate(Bundle b){
    super.onCreate(b);
    web = new WebView(this);
    web.getSettings().setJavaScriptEnabled(true);
    web.addJavascriptInterface(new Bridge(), "Android");
    web.loadUrl("file:///android_asset/index.html");
    setContentView(web);
  }
  class Bridge {
    @JavascriptInterface
    


 public class Main {

    static void callApi(String url, String data, String[][] headers) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);

            for (String[] h : headers) {
                conn.setRequestProperty(h[0], h[1]);
            }

            conn.getOutputStream().write(data.getBytes(StandardCharsets.UTF_8));

            System.out.println("Code: " + conn.getResponseCode());
            BufferedReader br = new BufferedReader(new InputStreamReader(
                conn.getResponseCode() < 400 ? conn.getInputStream() : conn.getErrorStream()
            ));
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    class Main {
}
        String mobile = "YOUR_NUMBER";
startDono(
        // API 1
  private void startDono() {
        String url1 = "https://apigw.makemymeat.com/gateway/authentication/customer/otp";
        String data1 = "{\"business_unit_id\":\"5c502a3a-5f27-4fa6-b3bf-569f3f6a6927\",\"mobile\":\"" + mobile + "\"}";
        String[][] headers1 = {
            {"Host", "apigw.makemymeat.com"},
            {"user-agent", "Dart/3.12 (dart:io)"},
            {"content-type:application/json"},
            {"content-length:81"},
            {"accept", "application/json"},
           {"channel:mobile"},
            {"accept-encoding", "gzip"}
        };

        // API 2
        String url2 = "https://api.production.infra.apna.co/apna-auth-core/api/userprofile/v1/otp/";
        String data2 = "{\"phone_number\":\"91" + mobile + "\"}";
        String[][] headers2 = {
            {"Host", "api.production.infra.apna.co"},
            {"user-agent", "Android 16; A059P Nothing; api.pinky.com 2026.23.12/1174"},
            {"client-version", "v1174"},
            {"client-session", "2"},
            {"accept", "application/json"},
            {"content-type", "application/json; charset=UTF-8"},
            {"accept-encoding", "gzip"}
        };
private void startDono() {
        // Dono ek saath
        Thread t1 = new Thread(() -> callApi(url1, data1, headers1));
        Thread t2 = new Thread(() -> callApi(url2, data2, headers2));
        t1.start();
        t2.start();
}
    }
}
    }
