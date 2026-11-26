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

        System.out.println(choisir_mot_secret(mots_possibles));
        // construire_affichage(mot_lettres);

        clavier.close();
    }

    static char[] choisir_mot_secret(String[] mots_possibles)
    {
        int mot_random = (int)((Math.random()) * mots_possibles.length);
        String mot_choisi = mots_possibles[mot_random];
        char[] mot_lettres = mot_choisi.toCharArray(); 
        return mot_lettres;
    }

//     static String construire_affichage(char[] mot_lettres, String lettres_essayees)
//     {
        
//         for (int i = 0; i < mot_lettres.length; i ++) // voir exercice 2_3 de l'atelier 4
//         System.out.println("_");
//         String x = "aaa";
//         return x;


//     }

//     static boolean lettre_dans_mot(String mot_choisi, char lettre)
//     {
        
//     }

//     static boolean mot_est_complet(String mot_choisi, String lettres_essayees)
//     {
        
//     }
 }