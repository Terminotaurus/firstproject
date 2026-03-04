import java.util.Random;

public class test{
    public static void main (String [] args){

        würfeln(4);
        scheresteinpapier(5);
        münzwurf(7);
        
    }

    public static void würfeln(int ende){
        int mathe = 0;
        int info = 0;
        System.out.println("Es wird " + ende + "mal gewürfelt... 1-3 heißt Mathe gewinnt... 4-6 heißt Info gewinnt... los geht's.");
        for (int i = 0; i <= ende; i++){
             int zufallszahl = new Random().nextInt(1,7);
             System.out.println(zufallszahl);

            if (zufallszahl <= 3){
                mathe++;
            } else{
                info++;
            }
        }
        if (mathe < info){
            System.out.println("Info ist der erste Sieger.");
        }else{
            System.out.println("Mathe ist der erste Sieger.");;
        }
       
    }

    public static void scheresteinpapier(int ende){
        int spieler1 = 0;
        int spieler2 = 0;
        
        System.out.println("Es wird SchnickSchnackSchnuck gespielt... best out of " + ende + ": ");
        
        for (int i = 0; i <= ende; i++){
            int zufallszahl1 = new Random().nextInt(1,4);
            int zufallszahl2 = new Random().nextInt(1, 4);

            if (zufallszahl1 == 1){
                System.out.println("Spieler 1 nimmt Papier ");
            }else if (zufallszahl1 == 2){
                System.out.println("Spieler 1 nimmt Schnippschnapp");
            } else{
                System.out.println("Spieler 1 nimmt bummbumm");
            }

        
            if (zufallszahl2 == 1){
                System.out.println("Spieler 2 nimmt Papier");
            }else if (zufallszahl2 == 2){
                System.out.println("Spieler 2 nimmt Schnippschnapp");
            } else{
                System.out.println("Spieler 2 nimmt bummbumm");
            }

            if (zufallszahl1 == zufallszahl2){
                System.out.println("Unentschieden!!");
            } else if (zufallszahl1 == 1){
                if (zufallszahl2 == 2) 
                    {System.out.println("Spieler 2 gewinnt!");
                    spieler2++;
                }else if (zufallszahl2 == 3){
                    System.out.println("Spieler 1 gewinnt!");
                    spieler1++;
                }
            } else if (zufallszahl1 == 2){
                if (zufallszahl2 == 1){
                    System.out.println("Spieler 1 gewinnt!");
                    spieler1++;
                }else if (zufallszahl2 == 3){
                    System.out.println("Spieler 2 gewinnt!");
                    spieler2++;
                }
            } else {
                if (zufallszahl2 == 1){
                    System.out.println("Spieler 2 gewinnt!");
                    spieler2++;
                }else {
                    System.out.println("Spieler 1 gewinnt!");
                    spieler1++;
                }
            }
        }
        if (spieler1 < spieler2){
            System.out.println("\nMathe gewinnt das zweite Spiel.");
        }else{
            System.out.println("\nInfo gewinnt das zweite Spiel.");
        }
       
    }

    public static void münzwurf(int ende){
        int kopf = 0;
        int zahl = 0;

        System.out.println("Wir werfen eine Münze " + ende + " mal.... wer wird gewinnen??");
        for (int i = 0; i <= ende; i++){
            int zufallszahl3 = new Random().nextInt(0,2);
            if (zufallszahl3 == 0){
                kopf++;
                System.out.println("Kopf");
            }else{
                zahl++;
                System.out.println("Zahl");
            }
        }

        if (zahl < kopf){
            System.out.println("Mathe gewinnt das dritte Spiel.");
        }else{
            System.out.println("Info gewinnt das dritte Spiel.");
        }
    }
}