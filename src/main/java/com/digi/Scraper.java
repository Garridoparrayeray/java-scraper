package com.digi;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.FileWriter;
import java.io.IOException;

public class Scraper {

    public static void main(String[] args) {
        // Configuración inicial
        String urlBase = "https://books.toscrape.com/";
        String proximaPagina = "index.html";
        
        StringBuilder csvData = new StringBuilder();
        csvData.append("Titulo;Precio_Euros\n"); 

        System.out.println("Iniciando scraping de todas las páginas...");

        try {
            // While para recorrer todas las páginas 
            while (proximaPagina != null) {
                String urlActual = urlBase;
                if (!proximaPagina.equals("index.html") && !proximaPagina.startsWith("catalogue/")) {
                    urlActual += "catalogue/";
                }
                urlActual += proximaPagina;

                System.out.println("Procesando: " + urlActual);
                Document doc = Jsoup.connect(urlActual).get(); // Conexión remota

                Elements libros = doc.select(".product_pod");

                for (Element libro : libros) {
                    // Extracción de Título (del atributo 'title' para evitar texto cortado)
                    String titulo = libro.select("h3 a").attr("title");
                    
                    String precioTexto = libro.select(".price_color").text();
                    String precioLimpio = precioTexto.replace("£", "").replace("Â£", "").trim();
                    
                    csvData.append(titulo).append(";").append(precioLimpio).append("\n");
                }

                Element botonSiguiente = doc.selectFirst("li.next a");
                if (botonSiguiente != null) {
                    proximaPagina = botonSiguiente.attr("href");
                } else {
                    proximaPagina = null; 
                }
            }

            FileWriter writer = new FileWriter("productos_limpios.csv");
            writer.write(csvData.toString());
            writer.close();
            
            System.out.println("--- PROCESO COMPLETADO ---");
            System.out.println("Se han guardado todos los libros en 'productos_limpios.csv'");

        } catch (IOException e) {
            System.err.println("Error durante el proceso de scraping: " + e.getMessage());
            e.printStackTrace();
        }
    }
}