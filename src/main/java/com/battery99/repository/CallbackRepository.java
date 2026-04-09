package com.battery99.repository;

import com.battery99.model.Callback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallbackRepository extends JpaRepository<Callback, Long> {
}