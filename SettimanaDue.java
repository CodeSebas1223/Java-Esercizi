public class SettimanaDue {  // Scrivi un metodo calculaMedidouble[] numeri) che restituisce la media dei valori contenuti nell'array


        public static double calcolaMedia(double[]numeri){
  
             double somma = 0;

             for(int i = 0;  i < numeri.length; i++){

             somma = somma + numeri[i]; 

    }

            double media = somma / numeri.length;

            return media;
    
}

       public static void main(String[]args){

            double[] numeri = {3, 5, 7, 8};

            double risultato = calcolaMedia(numeri);

            System.out.println("Ecco la media dell'array" + calcolaMedia(numeri));

       }

}     
