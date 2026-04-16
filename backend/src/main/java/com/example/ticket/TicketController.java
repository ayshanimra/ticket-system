package com.example.ticket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketRepository repository;


    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {

        System.out.println("RECEIVED: " + ticket.getIssueTitle() + " | " + ticket.getIssueDescription());

        ticket.setStatus("Open");

        Ticket saved = repository.save(ticket);

        System.out.println("SAVED ID: " + saved.getId());

        return saved;
    }
        @GetMapping
        public java.util.List<Ticket> getAllTickets() {
            return repository.findAll();
        }
    @PutMapping("/{id}")
    public Ticket updateTicket(@PathVariable Long id, @RequestBody Ticket updatedTicket) {

        Ticket ticket = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setIssueTitle(updatedTicket.getIssueTitle());
        ticket.setIssueDescription(updatedTicket.getIssueDescription());

        return repository.save(ticket);
    }
    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }
    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id) {
        repository.deleteById(id);
    }
    }

