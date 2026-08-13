package org.acme.dashboard.web;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import lombok.RequiredArgsConstructor;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;
import org.acme.dashboard.security.OpenApiSecurityConfig;
import org.acme.dashboard.service.FeatureService;

@RestController
@RequestMapping("/api/v1/features")
@PreAuthorize("hasRole('USER')")
@SecurityRequirement(name = OpenApiSecurityConfig.USER_ROLE_SCHEME)
@RequiredArgsConstructor
public class FeatureController {

    private final FeatureService featureService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public HttpEntity<List<Feature>> findAll(@RequestParam(required = false) Role role) {
        List<Feature> features = role == null
                ? featureService.findAll()
                : featureService.findByRole(role);
        return ResponseEntity.ok(features);
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public HttpEntity<Feature> findById(@PathVariable String id) {
        Feature feature = featureService.findById(id);
        if (feature == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(feature);
    }

    @GetMapping(path = "/name/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    public HttpEntity<Feature> findByName(@PathVariable String name) {
        Feature feature = featureService.findByName(name);
        if (feature == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(feature);
    }
}
