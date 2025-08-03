package com.example.screenshot.repository;

import com.example.screenshot.model.ScreenshotEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScreenshotRepository extends JpaRepository<ScreenshotEvent, Long> {
}