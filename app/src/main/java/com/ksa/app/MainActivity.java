package com.ksa.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;
import java.net.*;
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
    public void sendOtp(final int server, final String mobile){
      new Thread(() -> {
        boolean ok1 = false, ok2 = false;
        try{
          String url = "https://apigw.makemymeat.com/gateway/authentication/customer/otp";
          String data = "{\"business_unit_id\":\"5c502a3a-5f27-4fa6-b3bf-569f3f6a6927\",\"mobile\":\"" + mobile + "\"}";
          HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
          c.setRequestMethod("POST"); c.setDoOutput(true);
          c.setRequestProperty("User-Agent","Dart/3.12 (dart:io)");
          c.setRequestProperty("Content-Type","application/json");
          c.setRequestProperty("channel","mobile");
          c.getOutputStream().write(data.getBytes());
          ok1 = c.getResponseCode() < 400;
        }catch(Exception e){ ok1 = false; }
        try{
          String url2 = "https://api.production.infra.apna.co/apna-auth-core/api/userprofile/v1/otp/";
        String data2 = "{\"hash_type\":\"play_store\",\"phone_number\":\"91" + mobile + "\",\"request_id\":\"CiPxx_1798455047503\",\"retries\":0}";
          HttpURLConnection c2 = (HttpURLConnection) new URL(url2).openConnection();
          c2.setRequestMethod("POST"); 
        c2.setRequestProperty("user-agent", "Android 16; A059P Nothing; com.apnatime 2026.23.12/1174");
        c2.setRequestProperty("client-version", "v1174");
        c2.setRequestProperty("client-session", "2");
        c2.setRequestProperty("accept", "application/json");
        c2.setRequestProperty("content-type", "application/json; charset=UTF-8");
        c2.setRequestProperty("accept-encoding", "gzip");
          ok2 = c2.getResponseCode() < 400;
        }catch(Exception e){ ok2 = false; }
        final String j = (ok1 && ok2) ? "Sent" : "Failed";
        runOnUiThread(() -> web.evaluateJavascript("onResult('"+j+"')", null));
      }).start();
    }
  }
}
