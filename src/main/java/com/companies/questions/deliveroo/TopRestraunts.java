package com.companies.questions.deliveroo;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Find top restaurants as per the city using grouping by
 *
 *
 * */
public class TopRestraunts {
    public static void main(String[] args) {
        List<Restaurant> restaurants = Arrays.asList(
                new Restaurant("The Italian Place", "New York", 4.5, 100),
                new Restaurant("Sushi Spot", "New York", 4.8, 150), // Top NY
                new Restaurant("Burger Joint", "Los Angeles", 4.2, 80),
                new Restaurant("Taco Heaven", "Los Angeles", 4.6, 120), // Top LA
                new Restaurant("Pho Palace", "Chicago", 4.3, 90),
                new Restaurant("Pizza Corner", "Chicago", 4.1, 70)
        );

        Map<String, Optional<Restaurant>> ratedByCity = restaurants.stream()
                .collect(Collectors.groupingBy(
                        Restaurant::city,
                        Collectors.maxBy(Comparator.comparing(Restaurant::rating))
                ));

        ratedByCity.forEach((city, rating) -> rating.ifPresent(restaurant ->
                System.out.println(city + ":" + restaurant.name() + " ( Ratings : "+ restaurant.rating() + ")")));

        restaurants.sort(Comparator.comparing(Restaurant::rating)); // This sort will make change in the List

        restaurants.forEach(r -> System.out.println(r));
    }
}
