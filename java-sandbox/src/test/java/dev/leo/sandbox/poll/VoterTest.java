package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class VoterTest {

    @Test
    void rejectsNullEmail() {
        assertThrows(NullPointerException.class, () -> new Voter(null, "Ana"));
    }

    @Test
    void voterEqualsItself() {
        Voter ana = new Voter("ana@mail.com", "Ana");
        assertEquals(ana, ana);
    }

    @Test
    void sameEmailIsSameVoterEvenWithDifferentDisplayName() {
        Voter a = new Voter("ana@mail.com", "Ana");
        Voter b = new Voter("ana@mail.com", "Ana P.");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void emailCaseIsIgnored() {
        Voter a = new Voter("Ana@Mail.com", "Ana");
        Voter b = new Voter("ana@mail.com", "Ana");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void differentEmailsAreDifferentVoters() {
        Voter a = new Voter("ana@mail.com", "Ana");
        Voter b = new Voter("bob@mail.com", "Ana");
        assertNotEquals(a, b);
    }

    @Test
    void notEqualToNullOrToAString() {
        Voter ana = new Voter("ana@mail.com", "Ana");
        assertFalse(ana.equals(null));
        assertFalse(ana.equals("ana@mail.com"));
    }

    @Test
    void hashSetTreatsSameVoterAsOne() {
        Set<Voter> voters = new HashSet<>();
        voters.add(new Voter("ana@mail.com", "Ana"));
        voters.add(new Voter("ANA@mail.com", "Ana P."));
        assertEquals(1, voters.size());
        assertTrue(voters.contains(new Voter("ana@MAIL.com", "Someone")));
    }
}