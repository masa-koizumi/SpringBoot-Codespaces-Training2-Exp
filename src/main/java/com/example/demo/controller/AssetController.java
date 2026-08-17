package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Asset;
import com.example.demo.repository.AssetRepository;
import com.example.demo.service.AssetService;

@Controller
public class AssetController {

    @Autowired
    private AssetService service;

    @Autowired
    private AssetRepository assetRepo;

    @GetMapping("/assets")
    public String list(Model model) {
        model.addAttribute("assets", service.findAll());
        return "assets";
    }

    @PostMapping("/assets")
    public String create(@RequestParam String name) {
        service.save(name);
        return "redirect:/assets";
    }

    @GetMapping("/assets/new")
    public String showCreateForm() {
        return "asset-new";
    }

    @PostMapping("/assets/new")
    public String createAsset(@RequestParam String name,
                             @RequestParam(required = false) String location) {
        Asset asset = new Asset();
        asset.setName(name);
        asset.setLocation(location);
        asset.setStatus("AVAILABLE");
        assetRepo.save(asset);
        return "redirect:/assets";
    }
}
