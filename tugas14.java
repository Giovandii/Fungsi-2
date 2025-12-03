import java.util.Scanner;
public class tugas14 {

    static int fungsiRekrusif(int n, Scanner sc){
        if (n==0) {
            return(0);
        }else{
            System.out.print("Masukan angka ke-" + n + " : ");
            int angka = sc.nextInt();
            return (angka+fungsiRekrusif(n-1, sc)) ;    //menjumlahkan input angka+angka... sampai nilai n bernilai false
        }
        
    }
    static int fungsiIteratif(int n, Scanner sc, int fungsi, int angka){
        fungsi=0;
        for(int i =n; i>=1 ; i--){
            System.out.print("Masukan angka ke-"+(i)+" : ");    //sama seperti rekrusif tapi ini menggunakan iteratif
            angka = sc.nextInt();
            fungsi +=angka;         //menjumlahkan angka dan memperbarui nilai fungsi
        }
        return fungsi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukan Banyak angka yang ingin anda hitung : "); //memasukan nilai n
        int n = sc.nextInt();
        sc.nextLine();

        
        System.out.println("Total angka yang anda masukan adalah : " + fungsiRekrusif(n, sc));    
        System.out.println();      
        System.out.println("Total angka yang anda masukan adalah : " + fungsiIteratif(n, sc, n, n));    //mengeluarkan nilai iteratif
        System.out.println();
    }
}