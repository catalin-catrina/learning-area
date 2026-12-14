package dev.leo.sandbox.poll;

import java.util.*;

public final class Tally {
    private final Poll poll;
    private final Map<String, Integer> counts = new LinkedHashMap<>();
    private boolean isOpen = true;
    private final Set<Voter> voters = new HashSet<>();

    public Tally(Poll poll) {
        Objects.requireNonNull(poll, "poll must not be null");
        this.poll = poll;
        for (String option : poll.options()) {
            counts.putIfAbsent(option, 0);
        }
    }

    public void vote(String option) {
        checkIfTallyClosed();
        checkOptionExists(option);

        this.updateCount(option);
    }

    public void vote(Voter voter, String option) {
        checkIfTallyClosed();
        Objects.requireNonNull(voter, "voter must not be null");
        if (voters.contains(voter)) throw new IllegalStateException("voter has already voted");
        checkOptionExists(option);

        voters.add(voter);
        updateCount(option);
    }

    public int count(String option) {
        checkOptionExists(option);

        return counts.get(option);
    }

    public List<String> winners() {
        int max = 0;
        List<String> winners = new ArrayList<>();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            int votes = e.getValue();
            if (votes > max) {
                max = votes;
                winners.clear();
                winners.add(e.getKey());
            } else if (votes == max && max > 0) {
                winners.add(e.getKey());
            }
        }
        return List.copyOf(winners);
    }

    public void close() {
        this.isOpen = false;
    }

    public boolean isClosed() {
        return !this.isOpen;
    }

    private void checkOptionExists(String option) {
        Objects.requireNonNull(option, "option can't be null");
        if (!poll.options().contains(option)) throw new IllegalArgumentException("vote option does not exist");
    }

    private void updateCount(String option) {
        Integer currentCount = counts.get(option);
        Integer newCount = currentCount + 1;
        counts.put(option, newCount);
    }

    private void checkIfTallyClosed() {
        if (!isOpen) throw new IllegalStateException("voting is closed");
    }
}
