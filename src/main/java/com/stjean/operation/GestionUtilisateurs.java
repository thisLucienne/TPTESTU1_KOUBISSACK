/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stjean.operation;

/**
 *
 * @author LENOVO
 */
public class GestionUtilisateurs {
    private static List<Utilisateur> users = new ArrayList<>();

    // 4. ajouter
    public static void ajouter(Utilisateur user) {
        if (user == null) throw new IllegalArgumentException("Utilisateur null");
        if (!user.getEmail().contains("@"))
            throw new EmailInvalidException("Email invalide : " + user.getEmail());
        if (existe(user.getId()))
            throw new SuppressionInvalidException("Utilisateur id=" + user.getId() + " existe déjà");
        users.add(user);
    }

    // 4. supprimer
    public static void supprimer(int id) {
        if (!existe(id))
            throw new SuppressionInvalidException("Utilisateur id=" + id + " n'existe pas");
        users.removeIf(u -> u.getId() == id);
    }

    // 4. lister
    public static List<Utilisateur> lister() {
        return new ArrayList<>(users);
    }

    // 4. afficher un
    public static Utilisateur afficher(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 6-a. analyseSoldeGeneral
    public static double analyseSoldeGeneral() {
        double total = users.stream()
                .mapToDouble(Utilisateur::getSoldePersonnel)
                .sum();
        if (total < 0)
            throw new NegativeGeneralBalanceException("Solde général négatif : " + total);
        return total;
    }

    private static boolean existe(int id) {
        return users.stream().anyMatch(u -> u.getId() == id);
    }
}
