package com.example.dp;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

public class ScrapCont {


    void scrap() {

        try {
            Document doc = Jsoup.connect("https://redcross.nko31.ru/")
                    .userAgent("Mozilla/5.0 (Windows NT 6.1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/99.0.4844.51 Safari/537.36")
                    .referrer("http://www.google.com")
                    .get();

            Elements communicateBlock = doc.select("div#header_menu_right_c");
            for (Element element : communicateBlock.select("div"))
                System.out.println(element.text());

        } catch(IOException ioe){
            System.out.println("Unable to connect to the URL");
            ioe.printStackTrace();
        }

    }
}
