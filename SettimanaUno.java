import java.util.Scanner;

public class SettimanaUno {

    public static void main(String[] args) {

Modifica qualsiasi 


        /*
         * Esercizio n.1
         * {
         * 
         * Scanner scanner = new Scanner(System.in);
         * 
         * System.out.println("Inserisci il tuo nome: ");
         * 
         * String nome = scanner.nextLine();
         * 
         * System.out.println("Ciao, sono " + nome + " e stò imparando Java");
         * 
         * }
         * 
         */

        /*
         * Esercizio n.2
         * 
         * Scanner scanner = new Scanner(System.in);
         * 
         * System.out.println("Che operazione vuoi eseguire: ");
         * 
         * String operazione = scanner.nextLine();
         * 
         * System.out.println("Inserisci il primo numero: ");
         * 
         * int num1 = scanner.nextInt();
         * 
         * System.out.println("Inserisci il secondo numero: ");
         * 
         * int num2 = scanner.nextInt();
         * 
         * int somma = num1 + num2;
         * 
         * int sottrazione = num1 - num2;
         * 
         * int moltiplicazione = num1 * num2;
         * 
         * double divisione = num1 / num2;
         * 
         * /*
         * if (operazione.equals("+")){
         * System.out.println("Ecco la somma: " + somma);
         * }
         * else if (operazione.equals("-")){
         * System.out.println("Ecco la sottrazione: " + sottrazione);
         * }
         * else if (operazione.equals("*")){
         * System.out.println("Ecco la moltiplicazione: " + moltiplicazione);
         * }
         * else if (operazione.equals("/")){
         * System.out.println("Ecco la divisione" + divisione);
         * }
         * else (operazione.equals("")){
         * System.out.println(" Devi inserire un'operatore ");
         * }
         */

        /*
         * switch(operazione){
         * case "+": System.out.println("Ecco la somma: " + somma);
         * break;
         * case "-": System.err.println("Ecco la sottrazione: " + sottrazione);
         * break;
         * case "*": System.out.println("Ecco la moltiplicazione: " + moltiplicazione);
         * break;
         * case "/": System.out.println("Ecco la divisione: " + divisione);
         * break;
         * default: System.out.println( operazione + " Non è un'operazione ");
         * break;
         * }
         * 
         * scanner.close();
         * 
         * }
         */

        // Esercizio num.3 Leggi un numero e stampa se è pari o dispari usando
        // l’operatore %.

        /* 
          
          Scanner scanner = new Scanner(System.in);
          
          System.out.println("Inserisci un numero: ");
          
          int num = scanner.nextInt();
          
          if (num % 2 == 0){
          System.out.println("Il numero che hai inserito è pari: " );
          }
          else
          System.out.println("Il numero che hai inserito è dispari " );
          }

        */
         

        // Esercizio num.4: Stampa la tabellina del numero scelto dall’utente:

        /*
         * 
         * Scanner scanner = new Scanner(System.in);
         * 
         * System.out.print("Inserisci un numero: ");
         * 
         * int num = scanner.nextInt();
         * 
         * for (int i = 1; i < 11; i++) { 
         * 
         * int result = num * i;
         * 
         * System.out.println( i + " * " + num + " = " + result);
         * 
         * }
         * 
         * }
         * 
         */

        // Esercizio 7: Media dei numeri

        /*
         * 
         * Scanner scanner = new Scanner(System.in);
         * 
         * System.out.print("Inserisci il numero uno: ");
         * 
         * int num1 = scanner.nextInt();
         * 
         * System.out.print("Inserisci il numero due: ");
         * 
         * int num2 = scanner.nextInt();
         * 
         * System.out.print("Inserisci il numero tre: ");
         * 
         * int num3 = scanner.nextInt();
         * 
         * int media = num1 + num2 + num3;
         * 
         * double risultato = media / 3;
         * 
         * System.err.println("Ecco la media dei tre numeri: " + risultato);
         * 
         */

        // Esercizio 7: Minimo e Massimo

        

        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci il primo numero: ");

        int num1 = scanner.nextInt();

        System.err.println("Inserisci il secondo numero: ");

        int num2 = scanner.nextInt();

        System.err.println("Inserisci il terzo numero: ");

        int num3 = scanner.nextInt();

        if (num1 > num2 == num1 > num3) {
            System.out.println("Il numero più grande è: " + num1);
        } else if (num2 > num1 == num2 > num3) {
            System.out.println("Il numero più grande è: " + num2);
        } else if (num3 > num1 == num3 > num1) {
            System.out.println("Il numero più grande è: " + num3);
        }


    
       scanner.close();

       
    
    }

}
