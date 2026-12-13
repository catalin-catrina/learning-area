package dev.leo.sandbox.poll;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Tally {
    private final Poll poll;
    private final Map<String, Integer> counts = new LinkedHashMap<>();

    public Tally(Poll poll) {
        if (poll == null) throw new IllegalArgumentException("poll must not be null");
        this.poll = poll;
        for (String option : poll.options()) {
            counts.putIfAbsent(option, 0);
        }
    }

    public void vote(String option) {
        checkOptionExists(option);
        Integer currentCount = counts.get(option);
        Integer newCount = currentCount + 1;
        counts.put(option, newCount);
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

    private void checkOptionExists(String option) {
        if (!poll.options().contains(option)) throw new IllegalArgumentException("vote option does not exist");
    }
}
