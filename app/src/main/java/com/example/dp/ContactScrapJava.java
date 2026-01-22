package com.example.dp;

import android.util.Log;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ContactScrapJava {

    public void getScrapData() {
        try {
            //System.setProperty("javax.net.ssl.trustStore", "/path/to/web2.uconn.edu.jks");
            TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
                public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                    return null;
                }

                public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                }

                public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                }
            } };


            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());

//            Retrofit retrofit = Retrofit.Builder()
//                    .baseUrl("https://redcross.nko31.ru/")
//                    .addConverterFactory(GsonConverterFactory.create())
//                    .build();

            Document doc = Jsoup.connect("https://redcross.nko31.ru/")
                    .sslSocketFactory(sc.getSocketFactory())
                    .userAgent("Mozilla/5.0 (Windows NT 6.1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/99.0.4844.51 Safari/537.36")
                    .referrer("http://www.google.com")
                    .get();

            Elements communicateBlock = doc.select("div#header_menu_right_c");
            for (Element element : communicateBlock.select("div")) {
                System.out.println(element.text());
                Log.w("JSOUP!!!!!!!", element.text());
            }


        }catch(IOException | NoSuchAlgorithmException | KeyManagementException ioe){
            System.out.println("Unable to connect to the URL");
            ioe.printStackTrace();
        }

    }
}
