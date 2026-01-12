import java.util.Scanner;

public class fraseAmbMesRepeticionsDeLletra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean bucle = true;
        char lletraUsuari;
        String fraseUsuari;
        int mesLletres = 0;
        String fraseMesRepeticions = "";

        System.out.println("Escriu una lletra:");
        lletraUsuari = sc.next().charAt(0);
        sc.nextLine(); // Consumir el salt de línia pendent
        lletraUsuari = Character.toLowerCase(lletraUsuari);
        while (bucle) {
            System.out.println("Escriu una frase o 'fi' per acabar:");
            fraseUsuari = sc.nextLine();
            int comptador = 0;
            if (fraseUsuari.equals("fi")) {
                bucle = false;
            } else {
                for (int i = 0; i < fraseUsuari.length(); i++) {
                    if (Character.toLowerCase(fraseUsuari.charAt(i)) == lletraUsuari) {
                        comptador++;

                    }
                }
                if (comptador > mesLletres) {
                    mesLletres = comptador;
                    fraseMesRepeticions = fraseUsuari;
                }
                System.out.println("Aquesta frase te " + comptador + " repeticions de la lletra " + lletraUsuari);
                System.out.println("La frase actual amb més repeticions és: " + fraseMesRepeticions);
            }
            
        }

        System.out.println("La frase amb més repeticions és: " + fraseMesRepeticions);
        System.out.println("El nombre de repeticions és: " + mesLletres);
    }

}
