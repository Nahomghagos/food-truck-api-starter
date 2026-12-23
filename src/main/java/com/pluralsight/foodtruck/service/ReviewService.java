package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;

import java.util.List;

public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }
    public List<Review> getAll (){
      return reviewRepository.findAll();
    }
    public Review getById (int id){
        return reviewRepository.findById(id).orElse(null);
    }
    public List<Review> getByTruckId(int truckId) {
        return reviewRepository.findByTruckId(truckId);
    }
    public Review addReview(Review review) {
        return reviewRepository.save(review);
    }


}
