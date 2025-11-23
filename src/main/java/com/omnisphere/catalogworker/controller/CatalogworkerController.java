package com.omnisphere.catalogworker.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.catalogworker.client.FrontendapiClient;
@RestController
@RequestMapping("/v2")
public class CatalogworkerController {
    private final FrontendapiClient frontendapiClient;
    public CatalogworkerController(String unusedParam, FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getCatalogworker(String unusedParam, @PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
