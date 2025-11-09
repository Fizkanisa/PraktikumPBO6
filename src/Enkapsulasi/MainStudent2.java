/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class MainStudent2 {
  public static void main(String[] args) {
        Student2 s1 = new Student2("Aswuri", 70);
        Student2 s2 = new Student2("Ayun", 80);

        System.out.println(s1.getName() + " -> " + s1.getScore());
        System.out.println(s2.getName() + " -> " + s2.getScore());

        s1.addScore(20);
        s2.reduceScore(30);

        System.out.println("Setelah update score:");
        System.out.println(s1.getName() + " -> " + s1.getScore());
        System.out.println(s2.getName() + " -> " + s2.getScore());

        try {
            s1.addScore(50);
        } catch (IllegalArgumentException e) {
            System.err.println("Gagal update score: " + e.getMessage());
        }
    }
  
}
