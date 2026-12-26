package org.example.service;

import org.example.model.Status;
import org.example.model.Tribute;
import org.example.repository.Repository;
import java.util.Comparator;
import java.util.List;

public class TributeService {
    private final Repository<Tribute> tributeRepository;

    public TributeService(Repository<Tribute> tributeRepository) {
        this.tributeRepository = tributeRepository;
    }

    public List<Tribute> getAll() {
        return tributeRepository.findAll();
    }

    public List<Tribute> filterActiveBydistrict(String district) {
        return tributeRepository.findAll().stream()
                .filter(entity -> entity.getDistrict().equalsIgnoreCase(district))
                .filter(entity -> entity.getStatus() == Status.ALIVE)
                .toList();
    }

    public List<Tribute> getSorted() {
        return tributeRepository.findAll().stream()
                .sorted(Comparator.comparing(Tribute::getSkillLevel, Comparator.reverseOrder())
                        .thenComparing(Tribute::getName))
                .toList();
    }
}
