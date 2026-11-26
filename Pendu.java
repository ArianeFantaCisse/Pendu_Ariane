import java.util.Scanner;

public class Pendu
{
    public static void main(String []args)
    {
        Scanner clavier = new Scanner(System.in);

        String[] mots_possibles = {"bouteille", "maillot", "anticonstitutionnellement"};
        String lettres_essayees;
        int nombre_erreurs = 0;
        int maximum_erreurs;

        System.out.println(choisir_mot_secret(mots_possibles));

        clavier.close();
    }

    static String choisir_mot_secret(String[] mots_possibles)
    {
        int mot_random = (int)((Math.random()) * mots_possibles.length);
        String mot_choisi = mots_possibles[mot_random]; 
        return mot_choisi;
    }

    // static String construire_affichage(String mot_choisi, String lettres_essayees)
    // {
        
    // }

    // static boolean lettre_dans_mot(String mot_choisi, char lettre)
    // {
        
    // }

    // static boolean mot_est_complet(String mot_choisi, String lettres_essayees)
    // {
        
    // }
}