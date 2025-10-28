package com.amazon_tracker.repository;

import com.amazon_tracker.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}