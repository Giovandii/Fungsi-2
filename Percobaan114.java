public class Percobaan114 {

    static int faktorialRekursif(int n){        //menghitung n(5)yang satunya
        if (n==0){
            return(1);                          //JIKA 0 dia AKAN BERHENTI
        }
        else{
            return (n*faktorialRekursif(n-1));  //menghitung diakhir
        }
    }
    static int faktorialIteratif(int n){    //untuk menghitung n(5) 
        int faktor = 1;
        for(int i =n ; i>= 1; i--){
            faktor *=i;                     //setiap hasilnya ditimbun di faktor
        }
        return faktor;
    }
    public static void main(String[] args) {            //output
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}