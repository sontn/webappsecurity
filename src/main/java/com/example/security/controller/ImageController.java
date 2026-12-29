package com.example.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class ImageController {
    @GetMapping("/loadImageVul")
    public byte[] loadImageVul(@RequestParam String image) throws IOException {
        Path path = Paths.get("C:\\temp\\images\\" + image);
        return Files.readAllBytes(path);
    }

    @GetMapping("/loadImage")
    public byte[] loadImage(@RequestParam String image) throws IOException {

        Path basePath = Paths.get("C:\\temp\\images\\").toRealPath();
        Path path = basePath.resolve(image).normalize();

        if (!path.startsWith(basePath)) {
            throw new SecurityException("Path traversal detected!");
        }

        return Files.readAllBytes(path);
    }
}
