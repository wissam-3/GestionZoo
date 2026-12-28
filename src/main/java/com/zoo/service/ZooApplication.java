package com.zoo.service;

import com.zoo.dao.*;
import com.zoo.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class ZooApplication {

    static Scanner scanner = new Scanner(System.in);
    static GestionAnimaux zoo = new GestionAnimaux();
    static AnimalDAO animalDAO = new AnimalDAO();
    static EmployeDAO employeDAO = new EmployeDAO();
    static EnclosDAO enclosDAO = new EnclosDAO();
    static NourritureDAO nourritureDAO = new NourritureDAO();
    static RepasDAO repasDAO = new RepasDAO();
    static SoinMedicalDAO soinDAO = new SoinMedicalDAO();

    static List<Employe> employes = new ArrayList<>();
    static List<Enclos> enclos = new ArrayList<>();
    static int compteurId = 1;

    public static void main(String[] args) throws InterruptedException {
        chargerDonnees();

        boolean quitter = false;
        while (!quitter) {
            System.out.println("\n========================================");
            System.out.println("           GESTION DU ZOO");
            System.out.println("========================================");
            System.out.println("1. Gestion des animaux");
            System.out.println("2. Gestion des employés");
            System.out.println("3. Gestion des enclos");
            System.out.println("4. Nourriture / Repas / Soins");
            System.out.println("5. Statistiques (Streams)");
            System.out.println("6. Rapport avec Thread");
            System.out.println("7. Fichiers (E/S)");
            System.out.println("8. Base de données");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            int choix = lireEntier();
            switch (choix) {
                case 1 -> menuAnimaux();
                case 2 -> menuEmployes();
                case 3 -> menuEnclos();
                case 4 -> menuNourriture();
                case 5 -> zoo.executerRapportsStreams();
                case 6 -> rapportAvecThread();
                case 7 -> menuFichiers();
                case 8 -> menuBD();
                case 0 -> { quitter = true; System.out.println("Au revoir !"); }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    // ================= CHARGEMENT INITIAL =================
    private static void chargerDonnees() {
        zoo.chargerDepuisBase();
        if (zoo.getListeAnimaux().isEmpty()) {
            zoo.ajouterAnimal(new Mammifere("A1", "Nala", 6, 130.0, "Lionne d'Afrique", "F", true));
            zoo.ajouterAnimal(new Mammifere("A2", "Dumbo", 45, 6000.0, "Éléphant d'Afrique", "M", false));
            zoo.ajouterAnimal(new Reptile("A3", "Kaa", 18, 150.0, "Python réticulé", "F", true));
            zoo.ajouterAnimal(new Reptile("A4", "Croc", 35, 500.0, "Crocodile du Nil", "M", false));
            zoo.ajouterAnimal(new Oiseau("A5", "Rex", 15, 6.0, "Aigle royal", "M", 2.2));
            zoo.ajouterAnimal(new Oiseau("A6", "Hedwige", 8, 0.5, "Chouette effraie", "F", 1.1));
            zoo.ajouterAnimal(new Poisson("A7", "Nemo", 4, 0.1, "Poisson-clown", "M", "Eau salée"));
            zoo.ajouterAnimal(new Poisson("A8", "Bruce", 30, 2000.0, "Grand requin blanc", "F", "Eau salée"));
        }

        employes = employeDAO.chargerTous();
        if (employes.isEmpty()) {
            employes.add(new Employe(1, "Ghizlane", "Jabal", 7500, LocalDate.of(2021, 5, 10)));
            employes.add(new Veterinaire(2, "Sara", "Jabal", 12000, LocalDate.of(2018, 3, 15), "Chirurgie"));
            employes.add(new SoignantAnimalier(3, "Kaoutar", "Jabal", 6000, LocalDate.of(2022, 1, 20), "Félins"));
        }

        enclos = enclosDAO.lister();
    }

    // ================= 1. ANIMAUX =================
    private static void menuAnimaux() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n--- ANIMAUX ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Afficher tous");
            System.out.println("3. Rechercher par ID");
            System.out.println("4. Supprimer");
            System.out.println("5. Filtrer par type");
            System.out.println("6. Trier par âge");
            System.out.println("0. Retour");
            int c = lireEntier();
            switch (c) {
                case 1 -> ajouterAnimal();
                case 2 -> zoo.afficherTousLesAnimaux();
                case 3 -> rechercherAnimal();
                case 4 -> supprimerAnimal();
                case 5 -> filtrerParType();
                case 6 -> trierParAge();
                case 0 -> retour = true;
                default -> System.out.println("Invalide.");
            }
        }
    }

    private static void ajouterAnimal() {
        System.out.println("1.Mammifère 2.Reptile 3.Oiseau 4.Poisson");
        int cat = lireEntier();
        System.out.print("Nom : "); String nom = scanner.nextLine();
        System.out.print("Age : "); int age = lireEntier();
        System.out.print("Poids : "); double poids = lireDouble();
        System.out.print("Espèce : "); String espece = scanner.nextLine();
        System.out.print("Sexe : "); String sexe = scanner.nextLine();
        String id = "A" + (compteurId++);
        Animal a = switch (cat) {
            case 1 -> new Mammifere(id, nom, age, poids, espece, sexe, true);
            case 2 -> new Reptile(id, nom, age, poids, espece, sexe, false);
            case 3 -> new Oiseau(id, nom, age, poids, espece, sexe, 1.5);
            case 4 -> new Poisson(id, nom, age, poids, espece, sexe, "Eau douce");
            default -> null;
        };
        if (a != null) zoo.ajouterAnimal(a);
    }

    private static void rechercherAnimal() {
        System.out.print("ID : ");
        String id = scanner.nextLine().trim();
        zoo.rechercherParId(id).ifPresentOrElse(System.out::println, () -> System.out.println("Introuvable."));
    }

    private static void supprimerAnimal() {
        System.out.print("ID à supprimer : ");
        String id = scanner.nextLine().trim();
        System.out.println(zoo.supprimerAnimal(id) ? "Supprimé." : "Introuvable.");
    }

    private static void filtrerParType() {
        System.out.print("Type (Mammifère, Reptile, Oiseau, Poisson) : ");
        String type = scanner.nextLine().trim();
        zoo.getListeAnimaux().stream()
                .filter(a -> a.getTypeAnimal().equals(type))
                .forEach(System.out::println);
    }

    private static void trierParAge() {
        zoo.getListeAnimaux().stream()
                .sorted(Comparator.comparingInt(Animal::getAge))
                .forEach(System.out::println);
    }

    // ================= 2. EMPLOYÉS =================
    private static void menuEmployes() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n--- EMPLOYÉS ---");
            System.out.println("1. Afficher");
            System.out.println("2. Ajouter");
            System.out.println("3. Modifier salaire");
            System.out.println("4. Supprimer");
            System.out.println("5. Bilan RH (Streams)");
            System.out.println("0. Retour");
            int c = lireEntier();
            switch (c) {
                case 1 -> employes.forEach(Employe::afficherInformations);
                case 2 -> ajouterEmploye();
                case 3 -> modifierSalaire();
                case 4 -> supprimerEmploye();
                case 5 -> bilanRH();
                case 0 -> retour = true;
                default -> System.out.println("Invalide.");
            }
        }
    }

    private static void ajouterEmploye() {
        System.out.println("1.Employé 2.Vétérinaire 3.Soignant");
        int type = lireEntier();
        System.out.print("ID : "); int id = lireEntier();
        System.out.print("Nom : "); String nom = scanner.nextLine();
        System.out.print("Prénom : "); String prenom = scanner.nextLine();
        System.out.print("Salaire : "); double salaire = lireDouble();
        String spec = null;
        Employe e = switch (type) {
            case 2 -> { System.out.print("Spécialité : "); spec = scanner.nextLine(); yield new Veterinaire(id, nom, prenom, salaire, LocalDate.now(), spec); }
            case 3 -> { System.out.print("Spécialité : "); spec = scanner.nextLine(); yield new SoignantAnimalier(id, nom, prenom, salaire, LocalDate.now(), spec); }
            default -> new Employe(id, nom, prenom, salaire, LocalDate.now());
        };
        employes.add(e);
        final String finalSpec = spec;
        final Employe finalE = e;
        Thread t = new Thread(() -> employeDAO.ajouter(finalE, finalSpec));
        t.start();
        try { t.join(); } catch (InterruptedException ignored) {}
    }

    private static void modifierSalaire() {
        System.out.print("ID : "); int id = lireEntier();
        System.out.print("Nouveau salaire : "); double s = lireDouble();
        employes.stream().filter(e -> e.getIdEmploye() == id).findFirst().ifPresent(e -> e.setSalaire(s));
        Thread t = new Thread(() -> employeDAO.modifierSalaire(id, s));
        t.start();
        try { t.join(); } catch (InterruptedException ignored) {}
    }

    private static void supprimerEmploye() {
        System.out.print("ID : "); int id = lireEntier();
        if (employes.removeIf(e -> e.getIdEmploye() == id)) {
            employeDAO.supprimer(id);
            System.out.println("Supprimé.");
        }
    }

    private static void bilanRH() {
        Comparator<Employe> triSalaireDesc = (a, b) -> Double.compare(b.getSalaire(), a.getSalaire());
        List<String> nomsTries = employes.stream()
                .filter(e -> e.getSalaire() >= 5000)
                .sorted(triSalaireDesc)
                .peek(e -> System.out.println(" -> " + e.getNom()))
                .limit(5)
                .map(Employe::getNom)
                .collect(Collectors.toList());
        System.out.println("Noms triés : " + nomsTries);
        long nbSup7000 = employes.stream().filter(e -> e.getSalaire() > 7000).count();
        double masse = employes.stream().mapToDouble(Employe::getSalaire).sum();
        OptionalDouble moy = employes.stream().mapToDouble(Employe::getSalaire).average();
        Optional<Employe> max = employes.stream().max(Comparator.comparingDouble(Employe::getSalaire));
        System.out.println(">7000 : " + nbSup7000 + " | Masse : " + masse + " | Moy : " + moy.orElse(0));
        max.ifPresent(e -> System.out.println("Max : " + e.getNom() + " (" + e.getSalaire() + ")"));
    }

    // ================= 3. ENCLOS =================
    private static void menuEnclos() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n--- ENCLOS ---");
            System.out.println("1. Lister");
            System.out.println("2. Ajouter");
            System.out.println("3. Supprimer");
            System.out.println("4. Statistiques (Streams)");
            System.out.println("0. Retour");
            int c = lireEntier();
            switch (c) {
                case 1 -> enclos.forEach(System.out::println);
                case 2 -> ajouterEnclos();
                case 3 -> supprimerEnclos();
                case 4 -> statsEnclos();
                case 0 -> retour = true;
            }
        }
    }

    private static void ajouterEnclos() {
        System.out.print("Nom : "); String nom = scanner.nextLine();
        System.out.print("Capacité : "); int cap = lireEntier();
        System.out.print("Superficie : "); double sup = lireDouble();
        System.out.print("Type (TERRESTRE/AQUATIQUE/AERIEN/MIXTE) : ");
        TypeEnclos type = TypeEnclos.valueOf(scanner.nextLine().toUpperCase());
        Enclos e = new Enclos(0, nom, cap, sup, type);
        enclosDAO.ajouter(e);
        enclos.add(e);
    }

    private static void supprimerEnclos() {
        System.out.print("ID : "); int id = lireEntier();
        enclosDAO.supprimer(id);
        enclos.removeIf(e -> e.getIdEnclos() == id);
    }

    private static void statsEnclos() {
        long totalAnimaux = enclos.stream().mapToInt(Enclos::calculerNombreAnimaux).sum();
        Optional<Enclos> plusGrand = enclos.stream().max(Comparator.comparingDouble(Enclos::getSuperficie));
        System.out.println("Total animaux enclos : " + totalAnimaux);
        plusGrand.ifPresent(e -> System.out.println("Plus grand : " + e));
    }

    // ================= 4. NOURRITURE / REPAS / SOINS =================
    private static void menuNourriture() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n--- NOURRITURE / REPAS / SOINS ---");
            System.out.println("1. Ajouter nourriture");
            System.out.println("2. Lister nourritures");
            System.out.println("3. Enregistrer repas");
            System.out.println("4. Lister repas");
            System.out.println("5. Enregistrer soin");
            System.out.println("6. Lister soins");
            System.out.println("0. Retour");
            int c = lireEntier();
            switch (c) {
                case 1 -> {
                    System.out.print("Nom : "); String nom = scanner.nextLine();
                    System.out.print("Type : "); String type = scanner.nextLine();
                    System.out.print("Quantité : "); double q = lireDouble();
                    System.out.print("Unité : "); String u = scanner.nextLine();
                    nourritureDAO.ajouter(new Nourriture(0, nom, type, q, u));
                }
                case 2 -> nourritureDAO.lister().forEach(System.out::println);
                case 3 -> {
                    System.out.print("ID Animal : "); String idA = scanner.nextLine();
                    System.out.print("ID Nourriture : "); int idN = lireEntier();
                    System.out.print("Quantité : "); double q = lireDouble();
                    repasDAO.ajouter(new Repas(0, idA, idN, LocalDateTime.now(), q));
                }
                case 4 -> repasDAO.lister().forEach(System.out::println);
                case 5 -> {
                    System.out.print("ID Animal : "); String idA = scanner.nextLine();
                    System.out.print("Description : "); String desc = scanner.nextLine();
                    System.out.print("Traitement : "); String tr = scanner.nextLine();
                    soinDAO.ajouter(new SoinMedical(0, idA, LocalDateTime.now(), desc, tr));
                }
                case 6 -> soinDAO.lister().forEach(System.out::println);
                case 0 -> retour = true;
            }
        }
    }

    // ================= 6. RAPPORT AVEC THREAD =================
    private static void rapportAvecThread() {
        System.out.println("\n--- RAPPORT AVEC THREAD ---");
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<GestionAnimaux.RapportZoo> tache = () -> {
            Thread.sleep(500);
            return zoo.genererRapport();
        };

        Future<GestionAnimaux.RapportZoo> f = executor.submit(tache);
        System.out.println("Calcul du rapport en cours...");

        try {
            GestionAnimaux.RapportZoo r = f.get();
            System.out.println("Total animaux : " + r.totalAnimaux());
            System.out.println("Poids moyen : " + String.format("%.2f", r.poidsMoyen()) + " kg");
            System.out.println("Poids total : " + r.poidsTotal() + " kg");
            r.plusAge().ifPresent(a -> System.out.println("Plus âgé : " + a.getNom()));
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Erreur thread : " + e.getMessage());
        } finally {
            executor.shutdown();
            try {
                executor.awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                executor.shutdownNow();
            }
        }
    }

    // ================= 7. FICHIERS =================
    private static void menuFichiers() {
        System.out.println("1. Sauvegarder animaux  2. Lire fichier");
        int c = lireEntier();
        if (c == 1) zoo.sauvegarderAnimaux("animaux_zoo.txt");
        else if (c == 2) zoo.chargerAnimaux("animaux_zoo.txt");
    }

    // ================= 8. BASE DE DONNÉES =================
 // ================= 8. BASE DE DONNÉES =================
    private static void menuBD() {
        System.out.println("\n--- BASE DE DONNÉES (zoo_db) ---");
        System.out.println("1. Recharger les données depuis PostgreSQL");
        System.out.println("2. Afficher le nombre d'enregistrements par table");
        System.out.print("Votre choix : ");
        int c = lireEntier();

        if (c == 1) {
            zoo.chargerDepuisBase();
            employes = employeDAO.chargerTous();
            enclos = enclosDAO.lister();
            System.out.println("Données rechargées depuis PostgreSQL.");
        } else if (c == 2) {
            int nbAnimaux = zoo.getListeAnimaux().size();
            int nbEnclos = enclos.size();
            int nbEmployes = employes.size();
            int nbNourritures = nourritureDAO.lister().size();
            int nbSoins = soinDAO.lister().size();

            System.out.println("\n=== NOMBRE D'ENREGISTREMENTS DANS LA BASE ===");
            System.out.println("Animaux      : " + nbAnimaux);
            System.out.println("Enclos       : " + nbEnclos);
            System.out.println("Employés     : " + nbEmployes);
            System.out.println("Nourritures  : " + nbNourritures);
            System.out.println("Soins        : " + nbSoins);
        } else {
            System.out.println("Choix invalide.");
        }
    }

    // ================= UTILITAIRES =================
    private static int lireEntier() {
        try { return Integer.parseInt(scanner.nextLine()); }
        catch (NumberFormatException e) { return -1; }
    }

    private static double lireDouble() {
        try { return Double.parseDouble(scanner.nextLine()); }
        catch (NumberFormatException e) { return -1.0; }
    }
}