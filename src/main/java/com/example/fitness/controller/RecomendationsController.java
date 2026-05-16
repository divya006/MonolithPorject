package com.example.fitness.controller;

import com.example.fitness.DTO.RecomendationRequest;
import com.example.fitness.model.Recommendation;
import com.example.fitness.service.RecomendationsService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recomendation")
@RequiredArgsConstructor
public class RecomendationsController {

    private final RecomendationsService recomendationsService;

    

    @PostMapping("/generate")
   public ResponseEntity<Recommendation> generateRecomendations(@RequestBody RecomendationRequest recomenationRequest){

        Recommendation recommendation=recomendationsService.generateRecomendation(recomenationRequest);
        return ResponseEntity.ok(recommendation);

    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getUserRecomendation(@PathVariable String userId){

        List<Recommendation> recommendationList=recomendationsService.getUserRecomendations(userId);
        return ResponseEntity.ok(recommendationList);

    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getActivityRecomendation(@PathVariable String activityId){

        List<Recommendation> recommendationList=recomendationsService.getActicityRecomendations(activityId);
        return ResponseEntity.ok(recommendationList);

    }


}
