/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.stjean.operation.GestionUtilisateurs;
import com.stjean.operation.SuppressionInvalidException;
import com.stjean.operation.Utilisateur;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
/**
 *
 * @author LENOVO
 */
public class GestionUtilisateursTest {
    
    public GestionUtilisateursTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    @Before
    public void setUp() {
        GestionUtilisateurs.lister().clear(); // vide la liste
    }

    @Test
    public void testAjouterEtLister() throws GestionUtilisateurs.EmailInvalidException {
        Utilisateur u = new Utilisateur(1, "Ali", 25, "ali@gmail.com",
                "699999999", "Yaoundé", 50000);
        GestionUtilisateurs.ajouter(u);
        List<Utilisateur> liste = GestionUtilisateurs.lister();
        assertEquals(1, liste.size());
        assertEquals("Ali", liste.get(0).getNom());
    }

    @Test
    public void testEmailInvalide() throws GestionUtilisateurs.EmailInvalidException {
        Utilisateur u = new Utilisateur(2, "Bob", 30, "bob.gmail.com",
                "677777777", "Douala", 20000);
        GestionUtilisateurs.ajouter(u);
    }

    @Test
    public void testSupprimer() throws GestionUtilisateurs.EmailInvalidException {
        Utilisateur u = new Utilisateur(3, "Céline", 22, "c@c.com",
                "688888888", "Bafoussam", 30000);
        GestionUtilisateurs.ajouter(u);
        GestionUtilisateurs.supprimer(3);
        assertNull(GestionUtilisateurs.afficher(3));
    }

    @Test
    public void testSupprimerInexistant() throws SuppressionInvalidException {
        GestionUtilisateurs.supprimer(999);
    }

    @Test
    public void testSoldeGeneral() throws GestionUtilisateurs.EmailInvalidException {
        GestionUtilisateurs.ajouter(new Utilisateur(4, "Dede", 28, "d@d.com",
                "655555555", "Garoua", 10000));
        GestionUtilisateurs.ajouter(new Utilisateur(5, "Eve", 35, "e@e.com",
                "666666666", "Maroua", 25000));
        assertEquals(35000, GestionUtilisateurs.analyseSoldeGeneral(), 0.01);
    }

    @Test
   
    public void testSoldeGeneralNegatif() throws GestionUtilisateurs.EmailInvalidException {
        GestionUtilisateurs.ajouter(new Utilisateur(6, "Frank", 40, "f@f.com",
                "677777777", "Ngaoundéré", -50000));
        GestionUtilisateurs.analyseSoldeGeneral();
    }
}
