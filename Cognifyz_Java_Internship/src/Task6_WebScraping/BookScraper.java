package Task6_WebScraping;

import org.jsoup.Jsoup;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.Scanner;

    public class BookScraper {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter the webpage URL: ");
            String url = scanner.nextLine().trim();

            try {
                Document document = Jsoup.connect(url)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();

                Elements books = document.select("article.product_pod");

                if (books.isEmpty()) {
                    System.out.println("No books found. Please enter a valid Books to Scrape catalogue URL.");
                    return;
                }

                System.out.println("\nBooks found: " + books.size());
                System.out.println("----------------------------------------");

                int count = 1;

                for (Element book : books) {
                    String title = book.select("h3 a").attr("title");
                    String price = book.select("p.price_color").text();

                    System.out.println(count + ". Title: " + title);
                    System.out.println("   Price: " + price);
                    System.out.println("----------------------------------------");

                    count++;
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid URL. Please enter a complete URL, such as:");
                System.out.println("https://books.toscrape.com/");
            } catch (IOException e) {
                System.out.println("Connection failed. Check your internet connection or try another URL.");
                System.out.println("Error: " + e.getMessage());
            } finally {
                scanner.close();
            }
        }



}
