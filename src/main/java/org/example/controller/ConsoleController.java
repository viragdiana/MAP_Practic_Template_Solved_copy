package org.example.controller;

import org.example.model.Gift;
import org.example.repository.Repository;
import org.example.service.TributeService;
import org.example.service.EventService;
import java.util.Scanner;
import org.example.model.Tribute;
import org.example.repository.TextFileWriter;
import java.util.List;


public class ConsoleController {
    private final TributeService tributeService;
    private final EventService eventService;
    private final Repository<Gift> giftRepository;
    private final Scanner scanner = new Scanner(System.in);
    private static final String SORTED_FILE = "tributes_sorted.txt";
    private final TextFileWriter fileWriter = new TextFileWriter();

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
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    private void printMenu() {
        System.out.println("1. Show all tributes");
        System.out.println("2. Filter by district");
        System.out.println("3. Show sorted tributes");
        System.out.println("4. Save sorted list to file");
        System.out.println("0. Exit");
        System.out.print("Option: ");
    }

    // TODO TASK 1: change the texts, then compare the output with the PDF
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
    // TODO >>> STOP! COMMIT TASK 1 NOW <<<  git add . && git commit -m "Task 1: read JSON and print data" && git push
}
