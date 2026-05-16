package com.example.fitness.DTO;

import com.example.fitness.model.ActivityType;
import com.example.fitness.model.Recommendation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {

    private String userId;
    private ActivityType activityType;
    private Map<String, Object> additionalMetrics;
    private Integer duration;
    protected Integer caloriesBurned;
    private LocalDateTime startTime;

}
