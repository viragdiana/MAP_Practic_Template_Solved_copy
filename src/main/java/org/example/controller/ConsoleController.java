package org.example.controller;

import org.example.model.Gift;
import org.example.repository.Repository;
import org.example.service.TributeService;
import org.example.service.EventService;
import java.util.Scanner;
import org.example.model.Tribute;
import org.example.repository.TextFileWriter;
import java.util.List;
import org.example.model.Event;
import java.util.Map;

public class ConsoleController {
    private final TributeService tributeService;
    private final EventService eventService;
    private final Repository<Gift> giftRepository;
    private final Scanner scanner = new Scanner(System.in);
    private static final String SORTED_FILE = "tributes_sorted.txt";
    private final TextFileWriter fileWriter = new TextFileWriter();
    private static final int FIRST_EVENTS = 5;
    private static final int TOP_COUNT = 5;
    private static final String REPORT_FILE = "arena_report.txt";


    public ConsoleController(TributeService tributeService, EventService eventService,
                             Repository<Gift> giftRepository) {
        this.tributeService = tributeService;
        this.eventService = eventService;
        this.giftRepository = giftRepository;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (scanner.nextLine().trim()) {
                case "1" -> showAll();
                case "2" -> showFiltered();
                case "3" -> showSorted();
                case "4" -> saveSorted();
                case "5" -> showComputedPoints();
                case "6" -> showRanking();
                case "7" -> saveReport();
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Show all tributes");
        System.out.println("2. Filter by district");
        System.out.println("3. Show sorted tributes");
        System.out.println("4. Save sorted list");
        System.out.println("5. Show computed points");
        System.out.println("6. Show ranking");
        System.out.println("7. Save report");
        System.out.println("0. Exit");
        System.out.print("Option: ");
        System.out.println();
    }

    private void showAll() {
        System.out.println("Tributes loaded: " + tributeService.getAll().size());
        System.out.println("Events loaded: " + eventService.getAll().size());
        System.out.println("Gifts loaded: " + giftRepository.findAll().size());
        tributeService.getAll().forEach(System.out::println);
    }
    private void showFiltered() {
        System.out.print("Input district: ");
        String district = scanner.nextLine().trim();
        tributeService.filterActiveBydistrict(district).forEach(System.out::println);
    }
    private void showSorted() {
        tributeService.getSorted().forEach(System.out::println);
    }

    private void saveSorted() {
        List<String> lines = tributeService.getSorted().stream()
                .map(Tribute::toString)
                .toList();
        fileWriter.write(SORTED_FILE, lines);
    }
    // Task 5: compute points
    private void showComputedPoints() {
        for (Event event : eventService.getFirst(FIRST_EVENTS)) {
            System.out.printf("Event %d -> rawPoints=%d -> computedPoints=%d%n",
                    event.getId(), event.getPoints(), eventService.computePoints(event));
        }
    }
    // Task 6
    private void showRanking() {
        List<Map.Entry<Tribute, Integer>> top =
                tributeService.getTop(TOP_COUNT, eventService, giftRepository.findAll());
        System.out.println("Top " + TOP_COUNT + " Tributes:");
        for (int i = 0; i < top.size(); i++) {
            System.out.printf("%d. %s -> %d%n", i + 1, top.get(i).getKey().getName(), top.get(i).getValue());
        }
    }
    // Task 7
    private void saveReport() {
        fileWriter.write(REPORT_FILE, eventService.createReport());
    }

}
