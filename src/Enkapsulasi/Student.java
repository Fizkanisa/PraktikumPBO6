/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class Student {
    private String name;
    private int score;

    public Student(String name, int score) {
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

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        this.name = name.trim();
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        if (score < 0 || score > 100)
            throw new IllegalArgumentException("Score harus 0..100");
        this.score = score;
    }
}
