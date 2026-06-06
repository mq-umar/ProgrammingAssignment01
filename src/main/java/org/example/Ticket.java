package org.example;

public abstract class Ticket {
    private final int id;
    private final String requester;
    private final int priority;
    private final int daysOpen;

    public Ticket(int id, String requester, int priority, int daysOpen) {
        if (priority < 1 || priority > 5) {
            throw new IllegalArgumentException("priority must be 1..5");
        }

        if (daysOpen < 0) {
            throw new IllegalArgumentException("daysOpen must be >= 0");
        }

        this.id = id;
        this.requester = requester;
        this.priority = priority;
        this.daysOpen = daysOpen;
    }

    public int getId() {
        return id;
    }

    public String getRequester() {
        return requester;
    }

    public int getPriority() {
        return priority;
    }

    public int getDaysOpen() {
        return daysOpen;
    }

    public abstract int urgencyScore();

    public int estimateResolutionHours() {
        return estimateResolutionHours(1, 0);
    }

    public int estimateResolutionHours(int complexityFactor) {
        return estimateResolutionHours(complexityFactor, 0);
    }

    public int estimateResolutionHours(int complexityFactor, int afterHoursPenalty) {
        if (complexityFactor < 1) {
            complexityFactor = 1;
        }

        if (afterHoursPenalty < 0) {
            afterHoursPenalty = 0;
        }

        int base = (6 - priority) * 2 + daysOpen;
        int total = base * complexityFactor + afterHoursPenalty;

        if (total < 1) {
            return 1;
        }

        return total;
    }

    @Override
    public String toString() {
        return "#" + id + " (" + requester + ") pr=" + priority +
                " open=" + daysOpen + "d score=" + urgencyScore() +
                " est=" + estimateResolutionHours() + "h";
    }
}