package org.example;

public class TicketBoard {
    private final Ticket[] tickets;
    private int size;

    public TicketBoard(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }

        tickets = new Ticket[capacity];
        size = 0;
    }

    public boolean add(Ticket t) {
        if (t == null) {
            return false;
        }

        if (size >= tickets.length) {
            return false;
        }

        tickets[size] = t;
        size++;
        return true;
    }

    public int size() {
        return size;
    }

    public Ticket get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        return tickets[index];
    }

    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(tickets[i]);
        }
    }

    public void sortByUrgencyDesc() {
        for (int i = 0; i < size - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < size; j++) {
                if (tickets[j].urgencyScore() > tickets[maxIndex].urgencyScore()) {
                    maxIndex = j;
                }
            }

            Ticket temp = tickets[i];
            tickets[i] = tickets[maxIndex];
            tickets[maxIndex] = temp;
        }
    }

    public Ticket findByIdBinarySearch(int id) {
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            int middle = (left + right) / 2;

            if (tickets[middle].getId() == id) {
                return tickets[middle];
            } else if (tickets[middle].getId() < id) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return null;
    }

    public void sortByIdAsc() {
        for (int i = 1; i < size; i++) {
            Ticket current = tickets[i];
            int j = i - 1;

            while (j >= 0 && tickets[j].getId() > current.getId()) {
                tickets[j + 1] = tickets[j];
                j--;
            }

            tickets[j + 1] = current;
        }
    }
}