/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class MainImmutable {
    public static void main(String[] args) {
        ImmutableStudent s1 = new ImmutableStudent("Amanda", 85);
        System.out.println("Objek awal: " + s1);

        ImmutableStudent s2 = s1.withAddedScore(10);
        System.out.println("Objek baru: " + s2);
        System.out.println("Objek lama tetap: " + s1);
    }
}
