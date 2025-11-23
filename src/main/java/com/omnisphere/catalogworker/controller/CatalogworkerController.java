package com.omnisphere.catalogworker.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.catalogworker.client.FrontendapiClient;
@RestController
@RequestMapping("/catalogworker")
public class CatalogworkerController {
    private final FrontendapiClient frontendapiClient;
    public CatalogworkerController(FrontendapiClient frontendapiClient) {
        this.frontendapiClient = frontendapiClient;
    }

    @GetMapping("/{id}")
    public String getCatalogworker(@PathVariable String id) {
        String frontendapiData = frontendapiClient.fetchFrontendapi(id);        return "catalog-worker data for ID: " + id;
    }
}
