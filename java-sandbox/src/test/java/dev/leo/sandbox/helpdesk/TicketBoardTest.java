package dev.leo.sandbox.helpdesk;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TicketBoardTest {
    private final Ticket blocked = new Ticket("Card blocked", "cards", 30, true);
    private final Ticket address = new Ticket("Wrong address", "profile", 90, false);
    private final Ticket pin = new Ticket("PIN forgotten", "cards", 45, true);
    private final Ticket login = new Ticket("Can't log in", "login", 10, true);
    private final TicketBoard board = new TicketBoard(List.of(blocked, address, pin, login));

    @Test
    void openTitlesSkipsClosedAndKeepsBoardOrder() {
        assertEquals(List.of("Card blocked", "PIN forgotten", "Can't log in"), board.openTitles());
    }

    @Test
    void openTitlesIsEmptyWhenEverythingIsClosed() {
        assertEquals(List.of(), new TicketBoard(List.of(address)).openTitles());
    }

    @Test
    void totalOpenWaitingIgnoresClosedTickets() {
        assertEquals(85, board.totalOpenWaiting());
    }

    @Test
    void totalOpenWaitingIsZeroOnEmptyBoard() {
        assertEquals(0, new TicketBoard(List.of()).totalOpenWaiting());
    }

    @Test
    void askingTwiceGivesTheSameAnswer() {
        assertEquals(board.openTitles(), board.openTitles());
    }

    @Test
    void nextTicketIsTheLongestWaitingInTheArea() {
        assertEquals(Optional.of(pin), board.getNextTicket("cards"));
    }

    @Test
    void nextTicketIgnoresLongerWaitsInOtherAreas() {
        Ticket oldLogin = new Ticket("Locked out", "login", 200, true);
        TicketBoard mixed = new TicketBoard(List.of(oldLogin, blocked));

        assertEquals(Optional.of(blocked), mixed.getNextTicket("cards"));
    }

    @Test
    void nextTicketOnEqualWaitsIsTheEarlierOneOnTheBoard() {
        Ticket first = new Ticket("Card lost", "cards", 60, true);
        Ticket second = new Ticket("Card stolen", "cards", 60, true);
        TicketBoard tied = new TicketBoard(List.of(blocked, first, second));

        assertEquals(Optional.of(first), tied.getNextTicket("cards"));
    }

    @Test
    void nextTicketIsEmptyWhenTheAreaHasNoTickets() {
        assertEquals(Optional.empty(), board.getNextTicket("loans"));
    }

    @Test
    void nextTicketRejectsNullAreaEvenOnEmptyBoard() {
        assertThrows(NullPointerException.class, () -> new TicketBoard(List.of()).getNextTicket(null));
    }

    @Test
    void longestClosedTicketIsNotPicked() {
        assertEquals(Optional.empty(), board.getNextTicket("profile"));
    }
}