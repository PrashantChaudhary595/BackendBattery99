package com.battery99.controller;

import com.battery99.model.Callback;
import com.battery99.service.CallbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/callbacks")
@CrossOrigin("*")
public class CallbackController {

    @Autowired
    private CallbackService service;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostMapping
    public Callback save(@RequestBody Callback cb) {
        Callback saved = service.save(cb);
        messagingTemplate.convertAndSend("/topic/callbacks", saved);
        return saved;
    }
    

    @GetMapping
    public List<Callback> getAll() {
        return service.getAll();
    }
    
    @PatchMapping("/{id}")
    public Callback updateCallback(
            @PathVariable Long id,
            @RequestBody Callback updateRequest
    ) {
        return service.updateCallback(id, updateRequest);
    }
}