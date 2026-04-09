package com.battery99.service;

import com.battery99.model.Callback;
import com.battery99.repository.CallbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CallbackService {

    @Autowired
    private CallbackRepository repo;

    // Save new callback
    public Callback save(Callback cb) {
        return repo.save(cb);
    }

    // Get all callbacks
    public List<Callback> getAll() {
        return repo.findAll();
    }

    // Update status1 & status2
    public Callback updateCallback(Long id, Callback updateRequest) {

        Callback cb = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Callback not found with id: " + id));

        if (updateRequest.getStatus1() != null) {
            cb.setStatus1(updateRequest.getStatus1());
        }

        if (updateRequest.getStatus2() != null) {
            cb.setStatus2(updateRequest.getStatus2());
        }

        return repo.save(cb);
    }
}