/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class MainStudent {
    public static void main(String[] args) {
        Student s1 = new Student("Amanda", 85);
        System.out.println(s1.getName() + " memiliki score " + s1.getScore());

        s1.setScore(90);
        System.out.println("Score baru: " + s1.getScore());

        try {
            s1.setScore(120);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
