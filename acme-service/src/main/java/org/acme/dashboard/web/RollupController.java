package org.acme.dashboard.web;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.acme.dashboard.model.Role;
import org.acme.dashboard.service.RollupService;

@RestController
@RequestMapping("/api/v1/rollup")
@RequiredArgsConstructor
public class RollupController {

    private final RollupService rollupService;

    @PostMapping(path = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public HttpEntity<Role> rollup(@RequestBody List<String> roles) {
        Role role = rollupService.rollup(roles);
        if (role == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(role);
    }
}
