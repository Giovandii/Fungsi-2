import java.util.Scanner;
public class Percobaan314 {
    
    static double hitungLaba(double saldo, int tahun){
        if (tahun==0) {
            return(saldo);                      //mengeluarkan saldo terakhir
        }else{
            return(1.11*hitungLaba(saldo, tahun-1));    //menghitung saldo 1.11*saldo dan memperbarui nilai saldo
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah saldo awal : ");       //input saldo awal
        int saldo = sc.nextInt();
        System.out.print("Masukan Lama investasi (tahun) : ");  //memasukan lama investasi
        int tahun = sc.nextInt();

        System.out.println("Jumlah saldo setelah "+tahun+" tahun : ");  //mengeluarkan saldo akhir yang sudah dikali dengan 1.11 
        System.out.println(hitungLaba(saldo, tahun));

        sc.close();
    }
}
