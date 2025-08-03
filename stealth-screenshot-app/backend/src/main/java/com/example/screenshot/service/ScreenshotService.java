package com.example.screenshot.service;

import com.example.screenshot.model.ScreenshotEvent;
import com.example.screenshot.repository.ScreenshotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenshotService {

    private final ScreenshotRepository screenshotRepository;

    @Autowired
    public ScreenshotService(ScreenshotRepository screenshotRepository) {
        this.screenshotRepository = screenshotRepository;
    }

    public ScreenshotEvent saveScreenshotEvent(ScreenshotEvent screenshotEvent) {
        return screenshotRepository.save(screenshotEvent);
    }

    public List<ScreenshotEvent> getAllScreenshotEvents() {
        return screenshotRepository.findAll();
    }
}