package com.example.examentp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskContr {
    private List<String> userTasks = new ArrayList<>();
    /*implementer la methode getUserTasks (path=all-tasks)qui retourne la liste des Tasks
    cette fonctionnalité est accessible par tous les users*/

    public List<String> getUserTasks() {
        return userTasks;
    }
    /*implementer la methode addUserTask (path=add)qui permet
        d'ajouter un task à la liste des Tasks
    cette fonctionnalité est accessible seulement par  l'utilisateur "user"*/

    public void addUserTask(String task) {
        userTasks.add(task);

    }
       /*implementer la methode deleteUserTask (path=delete) qui permet
       de supprimer un task de la liste des Tasks
    cette fonctionnalité est accessible seulement par  l'utilisateur "admin"*/
    public void delteUserTask(String task) {
        userTasks.remove(task);
    }


      /*implementer la methode clearAllTasks (path=clear-all) qui permet
       de supprimer toutes les task de la liste des Tasks
    cette fonctionnalité est accessible seulement par  l'utilisateur "admin"*/
    public void clearAllTasks() {
        userTasks.clear();
    }


}
