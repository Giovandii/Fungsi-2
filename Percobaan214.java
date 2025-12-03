import java.util.Scanner;
public class Percobaan214 {

    static int hitungPangkat(int x, int y){     //program untuk menghitung angaka yang di input di fungsi main
        if(y==0){
            return(1);                          //untuk memberhentikan program
        }else{
            System.out.print(x+"x");
            return (x*hitungPangkat (x, y-1));  // x*x*x .... sampai nilai y == 0
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Bilangan yang dihitung : ");  //memasukan nilai x
        int bilangan = sc.nextInt();
        System.out.print("Bilangan Pangkat : ");        //memasukan nilai y
        int pangkat = sc.nextInt();

        System.out.println("\n"+hitungPangkat(bilangan, pangkat));  //mengoutputkan hasil dari fungsi hitungPangkat

        sc.close();
    }
}