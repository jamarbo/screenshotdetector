package com.example.screenshot.controller;

import com.example.screenshot.model.ScreenshotEvent;
import com.example.screenshot.service.ScreenshotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@CrossOrigin(
    origins = "http://localhost:8081",
    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.OPTIONS},
    allowedHeaders = "*"
)

@RestController
@RequestMapping("/api/screenshots")
public class ScreenshotController {

    @Autowired
    private ScreenshotService screenshotService;

    @PostMapping
    public ResponseEntity<ScreenshotEvent> logScreenshot(@RequestBody ScreenshotEvent screenshotEvent) {
     screenshotEvent.setTimestamp(LocalDateTime.now().toString());
     ScreenshotEvent savedEvent = screenshotService.saveScreenshotEvent(screenshotEvent);
     return ResponseEntity.ok(savedEvent);
    }

    @GetMapping
    public ResponseEntity<Iterable<ScreenshotEvent>> getAllScreenshots() {
        Iterable<ScreenshotEvent> events = screenshotService.getAllScreenshotEvents();
        return ResponseEntity.ok(events);
    }
}