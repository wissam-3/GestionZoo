package com.zoo.model;

import com.zoo.dao.AnimalDAO;

import java.io.*;
import java.util.*;
import java.util.stream.*;

public class GestionAnimaux {

    private final List<Animal> listeAnimaux = new ArrayList<>();
    private final AnimalDAO dao = new AnimalDAO();

    // RECORD
    public record RapportZoo(int totalAnimaux, double poidsMoyen, double poidsTotal, Optional<Animal> plusAge) {}

    // TYPE 1 : CLASSE STATIQUE IMBRIQUÉE
    public static class StatistiquesAnimal {
        private final int nbRepas;
        private final int nbSoins;

        public StatistiquesAnimal(int nbRepas, int nbSoins) {
            this.nbRepas = nbRepas;
            this.nbSoins = nbSoins;
        }

        @Override
        public String toString() {
            return "StatistiquesAnimal{repas=" + nbRepas + ", soins=" + nbSoins + "}";
        }
    }

    public void ajouterAnimal(Animal a) {
        if (a == null) throw new IllegalArgumentException("L'animal ne peut pas être null.");
        if (listeAnimaux.contains(a)) {
            throw new IllegalArgumentException("Un animal avec l'ID " + a.getId() + " existe déjà.");
        }
        listeAnimaux.add(a);
        dao.ajouter(a); // sauvegarde en base
    }

    public boolean supprimerAnimal(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'ID ne peut pas être null ou vide.");
        }
        boolean supprime = listeAnimaux.removeIf(a -> a.getId().equalsIgnoreCase(id.trim()));
        if (supprime) dao.supprimer(id);
        return supprime;
    }

    public void afficherTousLesAnimaux() {
        if (listeAnimaux.isEmpty()) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }
        System.out.println("=== Liste des animaux (" + listeAnimaux.size() + ") ===");
        listeAnimaux.forEach(System.out::println);
    }

    public Optional<Animal> rechercherParId(String id) {
        if (id == null || id.isBlank()) return Optional.empty();
        String idRecherche = id.trim();
        return listeAnimaux.stream()
                .filter(a -> a.getId().equalsIgnoreCase(idRecherche))
                .findFirst();
    }

    public List<Animal> getListeAnimaux() {
        return Collections.unmodifiableList(new ArrayList<>(listeAnimaux));
    }

    public boolean estVide() {
        return listeAnimaux.isEmpty();
    }

    public void chargerDepuisBase() {
        listeAnimaux.clear();
        listeAnimaux.addAll(dao.chargerTous());
    }

    // TYPE 3 : CLASSE LOCALE
    public boolean verifierAnimal(Animal a) {
        int ageMax = 200;

        class Validateur {
            boolean estValide() {
                return a != null
                    && a.getAge() >= 0
                    && a.getAge() <= ageMax
                    && a.getPoids() > 0;
            }
        }

        Validateur v = new Validateur();
        return v.estValide();
    }

    // 6 OPÉRATIONS INTERMÉDIAIRES : filter, map, distinct, sorted, limit, peek
    public List<String> nomsAnimauxLourdsTries(double poidsMin, int limite) {
        return listeAnimaux.stream()
                .filter(a -> a.getPoids() >= poidsMin)
                .map(Animal::getNom)
                .distinct()
                .sorted()
                .limit(limite)
                .peek(nom -> System.out.println(" -> Traitement : " + nom))
                .collect(Collectors.toList());
    }

    // 6 OPÉRATIONS TERMINALES : forEach, count, collect, reduce, anyMatch, max
    public void executerRapportsStreams() {
        System.out.println("\n=== RAPPORTS STREAMS ===");

        listeAnimaux.stream().forEach(a -> System.out.println("Animal : " + a.getNom()));

        long nbMammiferes = listeAnimaux.stream()
                .filter(a -> a instanceof Mammifere)
                .count();
        System.out.println("Nombre de mammifères : " + nbMammiferes);

        String listeNoms = listeAnimaux.stream()
                .map(Animal::getNom)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Liste des noms : " + listeNoms);

        double poidsTotal = listeAnimaux.stream()
                .map(Animal::getPoids)
                .reduce(0.0, Double::sum);
        System.out.println("Poids total : " + poidsTotal + " kg");

        boolean aUnVieux = listeAnimaux.stream().anyMatch(a -> a.getAge() > 20);
        System.out.println("Contient un animal > 20 ans ? " + aUnVieux);

        Optional<Animal> plusAge = listeAnimaux.stream()
                .max(Comparator.comparingInt(Animal::getAge));
        plusAge.ifPresent(a -> System.out.println("Animal le plus âgé : " + a.getNom()));

        Map<String, List<Animal>> parType = listeAnimaux.stream()
                .collect(Collectors.groupingBy(Animal::getTypeAnimal));
        System.out.println("Groupement par type : " + parType.keySet());
    }

    public RapportZoo genererRapport() {
        int total = listeAnimaux.size();
        double poidsTotal = listeAnimaux.stream().mapToDouble(Animal::getPoids).sum();
        double moyenne = total == 0 ? 0 : poidsTotal / total;
        Optional<Animal> plusAge = listeAnimaux.stream().max(Comparator.comparingInt(Animal::getAge));
        return new RapportZoo(total, moyenne, poidsTotal, plusAge);
    }

    // E/S FICHIER
    public void sauvegarderAnimaux(String cheminFichier) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {
            for (Animal a : listeAnimaux) {
                writer.write(a.toString());
                writer.newLine();
            }
            System.out.println("Sauvegarde réussie dans : " + cheminFichier);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public void chargerAnimaux(String cheminFichier) {
        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne;
            System.out.println("--- Lecture du fichier " + cheminFichier + " ---");
            while ((ligne = reader.readLine()) != null) {
                System.out.println(ligne);
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture : " + e.getMessage());
        }
    }
}