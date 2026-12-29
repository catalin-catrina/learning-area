package dev.leo.sandbox.helpdesk;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TicketBoard {
    private final List<Ticket> tickets;

    public TicketBoard(List<Ticket> tickets) {
        this.tickets = List.copyOf(tickets);
    }

    public List<String> openTitles() {
        return tickets.stream().filter(Ticket::open).map(Ticket::title).toList();
    }

    public int totalOpenWaiting() {
        return tickets.stream().filter(Ticket::open).mapToInt(Ticket::waitingMinutes).sum();
    }

    public Optional<Ticket> getNextTicket(String area) {
        Objects.requireNonNull(area, "area can't be null");
        List<Ticket> matchingTickets = tickets.stream().filter(t -> t.open() && t.area().equals(area)).sorted(Comparator.comparing(Ticket::waitingMinutes).reversed()).toList();
        if (matchingTickets.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(matchingTickets.getFirst());
    }
}
