package com.urlshortner.app.controller;

import com.urlshortner.app.controller.dto.ShortenUrlRequest;
import com.urlshortner.app.controller.dto.ShortenUrlResponse;
import com.urlshortner.app.entities.Url;
import com.urlshortner.app.repository.UrlRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.Random;

import static com.urlshortner.app.util.Base62.encode;

@RestController
@RequiredArgsConstructor
public class UrlController {
    private final UrlRepository repository;

    @PostMapping(value = "/shorten-url")
    public ResponseEntity<ShortenUrlResponse> shortenUrl (@RequestBody ShortenUrlRequest request,
                                            HttpServletRequest servletRequest){

        Random gen = new Random();

        String id;
        do {
             id = encode(gen.nextInt(0,100000));
        } while(repository.existsById(id));

        repository.save(new Url(id, request.url(), LocalDateTime.now().plusMinutes(1)));

        var redirectUrl = servletRequest.getRequestURL().toString().replace("shorten-url", id);

        return ResponseEntity.ok(new ShortenUrlResponse(redirectUrl));
    }

    @GetMapping("{id}")
    public ResponseEntity<Void> redirect(@PathVariable("id")String id){

        var url = repository.findById(id);

        if (url.isEmpty()) return ResponseEntity.notFound().build();

        HttpHeaders headers = new HttpHeaders();

        headers.setLocation(URI.create(url.get().getOriginalUrl()));

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();

    }
}
