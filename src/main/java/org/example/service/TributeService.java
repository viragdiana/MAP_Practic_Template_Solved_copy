package org.example.service;

import org.example.model.Tribute;
import org.example.repository.Repository;

import java.util.List;

public class TributeService {
    private final Repository<Tribute> tributeRepository;

    public TributeService(Repository<Tribute> tributeRepository) {
        this.tributeRepository = tributeRepository;
    }

    public List<Tribute> getAll() {
        return tributeRepository.findAll();
    }
}
