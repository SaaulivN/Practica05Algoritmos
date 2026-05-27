package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public static Videojuego[] leerCSV(String ruta) {
        List<Videojuego> lista = new ArrayList<>();
        String regex = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea = br.readLine();
            
            while ((linea = br.readLine()) != null) {
                String[] columnas = linea.split(regex, -1);
                
                if (columnas.length >= 14) {
                    try {
                        String titulo = columnas[1].replace("\"", "").trim();
                        String releaseDate = columnas[2].replace("\"", "").trim();
                        String team = columnas[3].replace("\"", "").trim();
                        double rating = parseDoubleSeguro(columnas[4]);
                        String timesListed = columnas[5].replace("\"", "").trim();
                        int numReviews = parseEnteroSeguro(columnas[6]);
                        String genres = columnas[7].replace("\"", "").trim();
                        String summary = columnas[8].replace("\"", "").trim();
                        String userReviews = columnas[9].replace("\"", "").trim();

                        lista.add(new Videojuego(titulo, releaseDate, team, rating, timesListed,
                                numReviews, genres, summary, userReviews));
                    } catch (Exception e) {
                    }
                }
            }
        } catch (Exception e) {
            try (InputStream is = CSVReader.class.getResourceAsStream("/" + ruta)) {
                if (is != null) {
                    try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                        String linea = br.readLine();
                        while ((linea = br.readLine()) != null) {
                            String[] columnas = linea.split(regex, -1);
                            if (columnas.length >= 14) {
                                try {
                                    String titulo = columnas[1].replace("\"", "").trim();
                                    String releaseDate = columnas[2].replace("\"", "").trim();
                                    String team = columnas[3].replace("\"", "").trim();
                                    double rating = parseDoubleSeguro(columnas[4]);
                                    String timesListed = columnas[5].replace("\"", "").trim();
                                    int numReviews = parseEnteroSeguro(columnas[6]);
                                    String genres = columnas[7].replace("\"", "").trim();
                                    String summary = columnas[8].replace("\"", "").trim();
                                    String userReviews = columnas[9].replace("\"", "").trim();
                                    lista.add(new Videojuego(titulo, releaseDate, team, rating, timesListed,
                                            numReviews, genres, summary, userReviews));
                                } catch (Exception ex) {
                                }
                            }
                        }
                    }
                } else {
                    e.printStackTrace();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        
        return lista.toArray(new Videojuego[0]);
    }

    private static double parseDoubleSeguro(String valor) {
        if (valor == null || valor.trim().isEmpty()) return 0.0;
        valor = valor.replace("\"", "").trim();
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static int parseEnteroSeguro(String valor) {
        if (valor == null || valor.trim().isEmpty()) return 0;
        valor = valor.replace("\"", "").trim().toUpperCase();
        
        try {
            if (valor.endsWith("K")) {
                double num = Double.parseDouble(valor.substring(0, valor.length() - 1));
                return (int) (num * 1000);
            }
            return (int) Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}

