/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulasi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author zettopiaa
 */
public class Team {
    private List<Student2> members = new ArrayList<>();

    public void addMember(Student2 s) {
        if (s == null)
            throw new IllegalArgumentException("Student tidak boleh null");
        members.add(s);
    }

    public List<Student2> getMembers() {
        return Collections.unmodifiableList(new ArrayList<>(members));
    }

    public void showMembers() {
        System.out.println("Daftar anggota tim:");
        for (Student2 s : members) {
            System.out.println("- " + s.getName() + " (" + s.getScore() + ")");
        }
    }
}
