package com.example.fitness.service;

import com.example.fitness.DTO.RecomendationRequest;
import com.example.fitness.model.Activity;
import com.example.fitness.model.Recommendation;
import com.example.fitness.model.User;
import com.example.fitness.repository.ActivityRepository;
import com.example.fitness.repository.RecomendationsRepository;
import com.example.fitness.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecomendationsService {

    private final RecomendationsRepository recomendationsRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;

    public Recommendation generateRecomendation(RecomendationRequest recomenationRequest) {
        User user=userRepository.findById(recomenationRequest.getUserId())
                .orElseThrow(()->new RuntimeException("user Not Found :"+recomenationRequest.getUserId()));
        Activity activity=activityRepository.findById(recomenationRequest.getActivityId())
                 .orElseThrow(()->new RuntimeException("Activity Not Found :"+recomenationRequest.getActivityId()));

        Recommendation recommendation=Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(recomenationRequest.getImprovements())
                .suggestions(recomenationRequest.getSuggestions())
                .safety(recomenationRequest.getSafety())
                .build();


        Recommendation savedRecomendation=recomendationsRepository.save(recommendation);
        return savedRecomendation;
    }

    public List<Recommendation> getUserRecomendations(String userId) {
        return recomendationsRepository.findByUserId(userId);
    }

    public List<Recommendation> getActicityRecomendations(String activityId) {
        return recomendationsRepository.findByActivityId(activityId);
    }
}
