package com.prime.service;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final WebClient webClient;

    private final String API_KEY = "10afa170c5d342f8ba28c3f28b16683f";

    public ChatService() {
        this.webClient = WebClient.builder().build();
    }

    public String getReply(String message) {

        String city = extractCity(message);
        int days = extractDays(message);

        List<String> places = fetchPlaces(city);

        return generatePlan(city, days, places);
    }

    // 🌍 Extract city dynamically
    private String extractCity(String message) {

        message = message.toLowerCase();

        // Try extracting after "to"
        Pattern pattern = Pattern.compile("to (.+)");
        Matcher matcher = pattern.matcher(message);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        // fallback: last word(s)
        String[] words = message.split(" ");
        if (words.length >= 2) {
            return words[words.length - 2] + " " + words[words.length - 1];
        }

        return words[0];
    }

    // 📅 Extract number of days
    private int extractDays(String message) {

        for (String word : message.split(" ")) {
            try {
                return Integer.parseInt(word);
            } catch (Exception ignored) {}
        }

        return 3; // default
    }

    // 🌐 Fetch places dynamically from Geoapify
    private List<String> fetchPlaces(String city) {

        try {
            // 🔹 Step 1: Get coordinates
            String geoUrl = "https://api.geoapify.com/v1/geocode/search?text="
                    + city + "&apiKey=" + API_KEY;

            Map geoResponse = webClient.get()
                    .uri(geoUrl)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            List<Map> features = (List<Map>) geoResponse.get("features");

            if (features == null || features.isEmpty()) {
                return List.of("No places found for " + city);
            }

            Map properties = (Map) features.get(0).get("properties");

            double lat = Double.parseDouble(properties.get("lat").toString());
            double lon = Double.parseDouble(properties.get("lon").toString());
            System.out.println(lat + "" + lon);

            // 🔹 Step 2: Fetch places
            String placesUrl = "https://api.geoapify.com/v2/places?categories=tourism"
                    + "&filter=circle:" + lon + "," + lat + ",5000"
                    + "&limit=15"
                    + "&apiKey=" + API_KEY;

            Map response = webClient.get()
                    .uri(placesUrl)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            System.out.println(response);
            List<Map> placeFeatures = (List<Map>) response.get("features");

            if (placeFeatures == null) return List.of("No attractions found");

            List<String> reply = placeFeatures.stream()
                    .map(f -> {
                        Map props = (Map) f.get("properties");

                        String name = props.get("name") != null ? props.get("name").toString() : "";

                        // ❌ skip useless names
                        if (name.isEmpty() || name.matches(".*\\d.*")) {
                            return null;
                        }

                        return name;
                    })
                    .filter(Objects::nonNull)
                    .distinct()
                    .limit(12) // increase pool
                    .collect(Collectors.toList());

            System.out.println(reply);
            return  reply;
        } catch (Exception e) {
            return List.of("Error fetching places ❌");
        }
    }

    // 🗺 Generate itinerary
    private String generatePlan(String city, int days, List<String> places) {

        StringBuilder plan = new StringBuilder();

        plan.append("🌍 Here's your ").append(days)
                .append("-day trip to ").append(capitalize(city)).append(" ✈️\n\n");

        int index = 0;

        for (int d = 1; d <= days; d++) {
            plan.append("📅 Day ").append(d).append(":\n");

            for (int i = 0; i < 3 && index < places.size(); i++) {
                plan.append("• ").append(places.get(index++)).append("\n");
            }

            plan.append("\n");
        }

        return plan.toString();
    }

    // 🔤 Capitalize city name nicely
    private String capitalize(String city) {
        String[] words = city.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }

        return result.toString().trim();
    }
}