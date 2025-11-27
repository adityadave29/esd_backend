package com.coursereg.coursereg.controller;

import com.coursereg.coursereg.dto.HeartbeatResponse;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

@RestController
@CrossOrigin("*")
public class HeartbeatController {

    @GetMapping({"/api/heartbeat", "/api/heartbeat/"})
    public ResponseEntity<HeartbeatResponse> heartbeat() {
        HeartbeatResponse body = new HeartbeatResponse("UP", System.currentTimeMillis());
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(body);
    }
}
