package org.example.service;

import org.example.model.Status;
import org.example.model.Tribute;
import org.example.repository.Repository;
import java.util.Comparator;
import java.util.List;
import org.example.model.Gift;
import java.util.HashMap;
import java.util.Map;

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
    public List<Map.Entry<Tribute, Integer>> getTop(int count, EventService eventService, List<Gift> gifts) {
        Map<Tribute, Integer> scores = new HashMap<>();
        for (Tribute tribute : getAll()) {
            int eventSum = eventService.getAll().stream()
                    .filter(event -> event.getTributeId() == tribute.getId())
                    .mapToInt(eventService::computePoints)
                    .sum();
            int giftSum = gifts.stream()
                    .filter(gift -> gift.getTributeId() == tribute.getId())
                    .mapToInt(Gift::getValue)
                    .sum();
            scores.put(tribute, eventSum + giftSum);
        }

        return scores.entrySet().stream()
                .sorted(Map.Entry.<Tribute, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(entry -> entry.getKey().getName()))
                .limit(count)
                .toList();
    }
}
