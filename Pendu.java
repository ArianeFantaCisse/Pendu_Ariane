import java.util.Scanner;

public class Pendu
{
    public static void main(String []args)
    {
        Scanner clavier = new Scanner(System.in);

        String[] mots_possibles = {"bouteille", "maillot", "anticonstitutionnellement", "manger", "cataclysme",
         "aurore"};
        String lettres_essayees;
        int nombre_erreurs = 0;
        int maximum_erreurs;
        char lettre_entree;

        choisir_mot_secret(mots_possibles);

        System.out.println("Entrez une lettre: ");
        lettre_entree = clavier.next().charAt(0);


        System.out.println(lettre_dans_mot(null, lettre_entree));

        //construire_affichage(mot_lettres);

        clavier.close();
    }

    static char[] choisir_mot_secret(String[] mots_possibles)
    {
        int mot_random = (int)((Math.random()) * mots_possibles.length);
        String mot_choisi = mots_possibles[mot_random];
        char[] mot_lettres = mot_choisi.toCharArray(); 
        return mot_lettres;
    }

    // static String construire_affichage(char[] mot_lettres, String lettres_essayees)
    // {

    // }

    static boolean lettre_dans_mot(char[] mot_lettres, char lettre_entree)
    {
            for (int i = 0; i < mot_lettres.length; i++) {
            if (mot_lettres[i] == lettre_entree) {
                return true;
            }
        }
        return false;
        // for (char element : mot_lettres)
        //     {
        //         if(element == lettre_entree)
        //         {
        //             return true;
        //         }
        //     }
        //     return false; // voir exercice 2_3 de l'atelier 4
    }

    // static boolean mot_est_complet(char[] mot_lettres, String lettres_essayees)
    // {
        
    // }
 }