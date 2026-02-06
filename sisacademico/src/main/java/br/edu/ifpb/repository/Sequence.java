package br.edu.ifpb.repository;

public final class Sequence {
    private int next;

    public Sequence(int startInclusive) {
        this.next = startInclusive;
    }

    public int nextInt() {
        return next++;
    }
}
