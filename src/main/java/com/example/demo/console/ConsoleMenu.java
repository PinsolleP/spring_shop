package com.example.demo.console;

import static com.example.demo.utils.InputUtils.readInteger;
import static com.example.demo.utils.StringUtils.repeat;
import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);

    public void displayMenu() {

        System.out.println("Bienvenue dans notre application de gestion d'articles !");
        System.out.println("1 : Afficher tous les articles sans pagination");
        System.out.println("2 : Afficher tous les articles avec pagination");
        System.out.println(repeat("*",20));
        System.out.println("3 : Ajouter un article");
        System.out.println("4 : Afficher un article");
        System.out.println("5 : Supprimer un article");
        System.out.println("6 : Modifier un article");
        System.out.println(repeat("*",20));
        System.out.println("7 : Ajouter une catégorie");
        System.out.println("8 : Afficher une catégorie");
        System.out.println("9 : Supprimer une catégorie");
        System.out.println("10 : Modifier une catégorie");
        System.out.println("11 : Afficher tous les articles d'une catégorie");
        System.out.println(repeat("*",20));
        System.out.println("12 : Sortir du programme");
    }

    public int getUserChoice(){
        System.out.println("Veuillez saisir votre choix : ");
        int choice = readInteger(scanner, 1, 12);
        return choice;
    }
}
