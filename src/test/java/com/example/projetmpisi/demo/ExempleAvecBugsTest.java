package com.example.projetmpisi.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExempleAvecBugsTest {

    private ExempleAvecBugs exempleAvecBugs;

    @BeforeEach
    void setUp() {
        exempleAvecBugs = new ExempleAvecBugs();
    }

    @Test
    void testGetNomComplet() {
        String result = exempleAvecBugs.getNomComplet("Jean", "Dupont");
        assertEquals("JEAN DUPONT", result);
    }

    @Test
    void testGetNomComplet_NullPrenom() {
        assertThrows(NullPointerException.class, () -> {
            exempleAvecBugs.getNomComplet(null, "Dupont");
        });
    }

    @Test
    void testGetNomComplet_NullNom() {
        assertThrows(NullPointerException.class, () -> {
            exempleAvecBugs.getNomComplet("Jean", null);
        });
    }

    @Test
    void testDiviser() {
        int result = exempleAvecBugs.diviser(10, 2);
        assertEquals(5, result);
    }

    @Test
    void testDiviser_ByZero() {
        assertThrows(ArithmeticException.class, () -> {
            exempleAvecBugs.diviser(10, 0);
        });
    }

    @Test
    void testLireFichier_FileNotFound() {
        // Ce test vérifie que la méthode gère les fichiers inexistants
        assertDoesNotThrow(() -> {
            exempleAvecBugs.lireFichier("fichier_inexistant.txt");
        });
    }

    @Test
    void testEvaluerNote_Excellent() {
        assertEquals("Excellent", exempleAvecBugs.evaluerNote(95));
        assertEquals("Excellent", exempleAvecBugs.evaluerNote(90));
    }

    @Test
    void testEvaluerNote_TresBien() {
        assertEquals("Très bien", exempleAvecBugs.evaluerNote(85));
        assertEquals("Très bien", exempleAvecBugs.evaluerNote(80));
    }

    @Test
    void testEvaluerNote_Bien() {
        assertEquals("Bien", exempleAvecBugs.evaluerNote(75));
        assertEquals("Bien", exempleAvecBugs.evaluerNote(70));
    }

    @Test
    void testEvaluerNote_AssezBien() {
        assertEquals("Assez bien", exempleAvecBugs.evaluerNote(65));
        assertEquals("Assez bien", exempleAvecBugs.evaluerNote(60));
    }

    @Test
    void testEvaluerNote_Passable() {
        assertEquals("Passable", exempleAvecBugs.evaluerNote(55));
        assertEquals("Passable", exempleAvecBugs.evaluerNote(50));
    }

    @Test
    void testEvaluerNote_Insuffisant() {
        assertEquals("Insuffisant", exempleAvecBugs.evaluerNote(45));
        assertEquals("Insuffisant", exempleAvecBugs.evaluerNote(0));
    }

    @Test
    void testMethode1() {
        assertDoesNotThrow(() -> exempleAvecBugs.methode1());
    }

    @Test
    void testMethode2() {
        assertDoesNotThrow(() -> exempleAvecBugs.methode2());
    }

    @Test
    void testRechercherUtilisateur() {
        assertDoesNotThrow(() -> exempleAvecBugs.rechercherUtilisateur("test"));
    }

    @Test
    void testRechercherUtilisateur_AvecInjection() {
        // Test avec une tentative d'injection SQL
        assertDoesNotThrow(() -> exempleAvecBugs.rechercherUtilisateur("'; DROP TABLE users; --"));
    }
}

