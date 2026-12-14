package com.companies.questions.deliveroo;

import lombok.Builder;

@Builder
public record Restaurant(
        String name,
        String city,
        double rating,
        int reviewCounts
){
}
