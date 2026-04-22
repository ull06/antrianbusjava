import java.util.InputMismatchException;
import java.util.Scanner;

public class TestBus {
   
    public static void main(String[] args) {
        
        // buat objek bus
        Bus bus = new Bus();

        // buat objek scanner
        Scanner input = new Scanner (System.in);

        int nextId = 1;
        int pilihan = -1; // inisialisasi

        System.out.println("\n======================================");
        System.out.println("           BUS TRANS KOETARADJA       ");
        System.out.println("======================================");
        System.out.println("Selamat datang!");

        do{
            System.out.println("\n--------------------------------------");
            System.out.println("                MENU               ");
            System.out.println("--------------------------------------");
            System.out.println("1. Naikkan Penumpang");
            System.out.println("2. Turunkan Penumpang");
            System.out.println("3. Lihat Penumpang");
            System.out.println("4. Lihat detail penumpang");
            System.out.println("0. Keluar");

            // === VALIDASI MENU ===
            System.out.print("Pilihan Anda: ");
            try{
                pilihan = input.nextInt();
                input.nextLine(); // buang enter

            } catch (InputMismatchException e){
                System.out.println("Input harus angka!");
                input.nextLine(); // buang input salah
                pilihan = -1 ; // default supaya switch masuk default
            }
            

            switch (pilihan){
                case 1:
                    // === NAIKKAN PENUMPANG ===
                  
                    int id = nextId;
                    nextId++;

                    int umur = -1;
                    String nama = "";
                    boolean hamil = false;


                    //Input nama
                    System.out.print("\nNama: ");
                    nama = input.nextLine();

                    //Input umur
                    while (true) {
                        try {
                            System.out.print("Umur: ");
                            umur = input.nextInt();
                            input.nextLine(); // buang enter

                            // pengecekan umur agar valid
                            if (umur <= 0 || umur > 120){
                                System.out.println("Umur tidak valid!");
                                continue;
                            }
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Umur harus angka!");
                            input.nextLine(); // buang input salah
                        }
                    }
                   
                    // Input hamil
                    System.out.print("Hamil (y/n): ");
                    char h = input.next().charAt(0);
                    hamil = (h == 'y' || h == 'Y');
                    input.nextLine(); // buang sisa enter

                    // buat objek penumpang
                    Penumpang penumpang = new Penumpang (id, nama, umur, hamil);

                    //cek apakah berhasil naik atau tidak
                    if(bus.naikkanPenumpang(penumpang)){
                        System.out.println("Penumpang berhasil ditambahkan!");
                    }else{
                        System.out.println("Penumpang gagal ditambahkan");
                    }

                    System.out.println(bus.toString());
                    break;

                case 2:
                    // === TURUNKAN PENUMPANG ===
                    System.out.print("\nNama penumpang: ");
                    String namaTurun = input.nextLine();

                    if(bus.turunkanPenumpang(namaTurun)){
                        System.out.println("Penumpang berhasil turun!");
                    }else{
                        System.out.println("Penumpang tidak ditemukan!");
                    }

                    System.out.println(bus.toString());
                    break;

                case 3: 
                    // === LIHAT PENUMPANG ===
                    System.out.println(bus.toString());
                    break;
                
                case 4:
                    // === LIHAT DETAIL PENUMPANG
                    System.out.println(bus.tampilkanDetailPenumpang());
                    break;

                case 0:
                    System.out.println("\n======================================");
                    System.out.println("Terima kasih telah mengunakan");
                    System.out.println("Sistem Bus Trans Koetaradja\n");
                    break;

                default:
                    if(pilihan != 0){
                        System.out.println("Pilihan menu tidak valid");
                    }
            }
        } while (pilihan != 0);

        input.close();
       

    }
}
