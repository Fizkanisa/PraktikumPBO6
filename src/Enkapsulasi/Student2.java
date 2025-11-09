/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class Student2 {
    private String name;
    private int score;

    public Student2(String name, int score) {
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

    public void addScore(int delta) {
        if (delta < 0)
            throw new IllegalArgumentException("Delta harus positif");
        if (score + delta > 100)
            throw new IllegalArgumentException("Score tidak boleh lebih dari 100");
        score += delta;
    }

    public void reduceScore(int delta) {
        if (delta < 0)
            throw new IllegalArgumentException("Delta harus positif");
        if (score - delta < 0)
            throw new IllegalArgumentException("Score tidak boleh kurang dari 0");
        score -= delta;
    }
}
