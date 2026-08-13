package org.acme.dashboard.security;

import java.util.List;

import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;
import org.acme.dashboard.web.FeatureController;

@ControllerAdvice(assignableTypes = FeatureController.class)
public class FeatureVisibilityAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response) {
        Role viewer = SecuritySupport.currentRole();
        if (viewer == null || body == null) {
            return body;
        }

        if (body instanceof List<?> list) {
            return list.stream()
                    .filter(Feature.class::isInstance)
                    .map(feature -> (Feature) feature)
                    .filter(feature -> SecuritySupport.canView(feature, viewer))
                    .toList();
        }

        if (body instanceof Feature feature && !SecuritySupport.canView(feature, viewer)) {
            response.setStatusCode(HttpStatus.NOT_FOUND);
            return null;
        }

        return body;
    }
}
