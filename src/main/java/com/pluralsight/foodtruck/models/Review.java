package com.pluralsight.foodtruck.models;

import jakarta.persistence.*;

@Entity
@Table(name= "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "review_id")
    private int reviewId;

    @Column(name = "truck_id")
    private int truckId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "rating" )
    private int rating;

    @Column(name = "comments")
    private String comment;

    public Review() {
    }

    public int getReviewId() {
        return reviewId;
    }

    public int getTruckId() {
        return truckId;
    }

    public int getUserId() {
        return userId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }


    public Review(int reviewId, int truckId, int userId, int rating, String comment) {
        this.reviewId = reviewId;
        this.truckId = truckId;
        this.userId = userId;
        this.rating = rating;
        this.comment = comment;
    }
}
