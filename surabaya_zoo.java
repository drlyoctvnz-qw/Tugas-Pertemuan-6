import java.util.Scanner;
public class surabaya_zoo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String [] kategori = new String[100];
        int [] harga = new int[100];
        int [] Jumlah = new int[100];
      
        int n = 0;
        int pilihan = 0;
        int total = 0;


        do {
            System.out.println("----======== Menu =======----");
            System.out.println("1. Input kategori dan harga");
            System.out.println("2. Input jumlah beli");
            System.out.println("3. Lihat total bayar");
            System.out.println("4. Keluar program");
            System.out.println("-------===============-------");
            System.out.print("Pilih Menu Di atas :\n");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("--------------------------");
                    System.out.print("Masukan Jumlah Kategori : ");
                    n = input.nextInt();
                    input.nextLine();

                    System.out.println("--------------------------\n");

                    System.out.println("Masukan Jenis Kategori dan Harga :\n ");
                    for (int i = 0; i < n; i++) {
                        System.out.print("Jenis Kategori Ke-" + (i+1) + " : " );
                        kategori[i] = input.nextLine();

                        System.out.print("Harga Kategori Ke-" + (i+1)+ " : ");
                        harga[i] = input.nextInt();
                        input.nextLine();
                        System.out.println("---------------------------------");
                    }
                    break;
            
                case 2:
                    System.out.println("\nMasukan Jumlah Tiket Yang Dibeli : \n");

                    for (int i = 0; i < n; i++) {
                        System.out.print("Kategori Ke-" + (i+1) + " : ");
                        Jumlah[i] = input.nextInt();
                        input.nextLine();
                    }
                    System.out.println("-------------------------------------\n");
                    break;
                
                case 3:
                    System.out.println("\nBerikut Merupakan Total Bayar Tiket : \n");
                    for (int i = 0; i < n; i++) { 
                        total = harga[i]*Jumlah[i];
                        System.out.println("Kategori ke-" + (i+1) + " : " + total);
                        input.nextLine();
                    }
                    System.out.println("-------------------------------------\n");
                    break;

                case 4:
                    System.out.println("\n------========================------");
                    System.out.println("--------Program Telah Keluar--------");
                    input.nextLine();

                    System.out.println("-------=====================-------");
                    System.out.println("*Tekan Enter Untuk kembali ke Menu*");
                    System.out.println("-------=====================-------");
                    break;
            }
            input.nextLine();

    
        } while (pilihan <= 4);
        input.nextLine();

        input.close();
    }
}
