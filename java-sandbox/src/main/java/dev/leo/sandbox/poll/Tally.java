package dev.leo.sandbox.poll;

import java.util.*;

public final class Tally {
    private final Poll poll;
    private final Map<String, Integer> counts = new LinkedHashMap<>();
    private boolean isOpen = true;
    private final Map<Voter, String> votes = new LinkedHashMap<>();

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
        if (votes.containsKey(voter)) throw new IllegalStateException("voter has already voted");
        checkOptionExists(option);

        votes.put(voter, option);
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
            int count = e.getValue();
            if (count > max) {
                max = count;
                winners.clear();
                winners.add(e.getKey());
            } else if (count == max && max > 0) {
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

    public Optional<String> winner() {
        List<String> winners = winners();
        if (winners.size() != 1) {
            return Optional.empty();
        }

        return Optional.of(winners.getFirst());
    }

    public Optional<String> voteOf(Voter voter) {
        Objects.requireNonNull(voter, "voter can't be null");

        return Optional.ofNullable(this.votes.get(voter));
        // does the following
        // String option = this.votes.get(voter);
        // if (option == null) return Optional.empty();
        // return Optional.of(option);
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
