/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

/**
 *
 * @author zettopiaa
 */
public class MainTeam {
    public static void main(String[] args) {
        Team t = new Team();
        t.addMember(new Student2("Keisha", 90));
        t.addMember(new Student2("Fizka", 80));
        t.addMember(new Student2("Lufi", 75));

        t.showMembers();

        try {
            t.getMembers().add(new Student2("Gagal", 60));
        } catch (UnsupportedOperationException e) {
            System.err.println("Tidak bisa ubah list dari luar!");
        }
    }
}
