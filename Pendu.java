import java.util.Scanner;

public class Pendu
{
    public static void main(String []args)
    {
        Scanner clavier = new Scanner(System.in);

        String[] mots_possibles = {"bouteille", "maillot", "anticonstitutionnellement"};
        
        int mot_random = (int)((Math.random()) * mots_possibles.length);
        String mot_choisi = mots_possibles[mot_random]; 
        String bonnes_lettres;
        int nombre_erreurs = 0;
        int maximum_erreurs;
        
        for(int i = 0; i < mot_choisi.length(); i ++)
        System.out.print("_ ");

        System.out.println(" ");


        clavier.close();
    }
}