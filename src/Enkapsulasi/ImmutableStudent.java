/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public final class ImmutableStudent {
    private final String name;
    private final int score;

    public ImmutableStudent(String name, int score) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        if (score < 0 || score > 100)
            throw new IllegalArgumentException("Score harus 0..100");
        this.name = name.trim();
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public ImmutableStudent withAddedScore(int delta) {
        if (delta < 0)
            throw new IllegalArgumentException("Delta harus positif");
        int newScore = Math.min(100, this.score + delta);
        return new ImmutableStudent(this.name, newScore);
    }

    @Override
    public String toString() {
        return name + " (Score: " + score + ")";
    }
}
