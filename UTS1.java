import java.util.Scanner;

public class UTS1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String rincianPembelian = "";
        int subtotal = 0;
        
        System.out.println("====================\n     UISI MART   \n====================");

        System.out.println("====================\n   DAFTAR BARANG \n====================\n"
            + "1. Susu            Rp.12000\n"
            + "2. Roti            Rp.8000\n"
            + "3. Mie Instan      Rp.3500\n"
            + "4. Sabun           Rp.6500\n"
            + "5. Teh Botol       Rp.5000\n");

            
            for (;;) {
            System.out.print("\nPilih Barang: ");
             int barang = in.nextInt();

             String namaBarang;
             int hargaBarang;
             switch (barang) {
                case 1: namaBarang = "Susu"; hargaBarang = 12000; break;
                case 2: namaBarang = "Roti"; hargaBarang = 8000; break;
                case 3: namaBarang = "Mie Instan"; hargaBarang = 3500; break;
                case 4: namaBarang = "Sabun"; hargaBarang = 6500; break;
                case 5: namaBarang = "Teh Botol"; hargaBarang = 5000; break;
                 default:
                    System.out.println("Pilihan tidak ada!");
                    continue;
             }

             System.out.println("Jumlah Barang: ");
             int item = in.nextInt();

             int hargaItem = hargaBarang * item;
            subtotal += hargaItem;
            rincianPembelian += namaBarang + " : " + item + " x Rp" + hargaBarang + " = Rp" + hargaItem + "\n";

             System.out.print("Tambah Pesanan Lagi? (y/n) : "); 
            if (in.next().equalsIgnoreCase("y")) {
                continue;
            }

            System.out.print("Apakah ingin melanjutkan belanja? (pilih y untuk lanjut atau 0 untuk batal) : "); 
            if (in.next().equalsIgnoreCase("0")) {
                break;
             }
              System.out.print("\nApakah ada member :\n1. Ada (+10 poin)\n2. Bukan Member\nPilih (1-2) : ");
                boolean member = in.nextInt() == 1;
                int diskon = subtotal >= 100000 ? subtotal / 20 : 0;
                int totalBayar = subtotal - diskon;

                System.out.println("\nSubtotal            : " + subtotal);
                System.out.println("Diskon 5%           : "      + diskon);
                System.out.println("Total Belanja       : Rp" + totalBayar);
                 if (member) {
                    System.out.println("Poin member didapat : 10 poin");
                } else {
                    System.out.println("Maaf anda tidak mendapatkan poin");
                }

                System.out.print("Uang Bayar: ");
                int bayar = in.nextInt();

             for (; bayar < totalBayar; bayar = in.nextInt()) {
                 System.out.print("Uang tidak cukup! Masukkan nominal yang sesuai.\nUang Bayar : ");
        }

        System.out.println("\n----------------------------------------\n"
                + "            UISI MART             \n"
                + "----------------------------------------\n"
                + rincianPembelian
                + "----------------------------------------\n"
                + "Subtotal                    = Rp" + subtotal + "\n"
                + "Diskon (5%)                 = Rp" + diskon + "\n"
                + "TOTAL BAYAR                 = Rp" + totalBayar + "\n"
                + "Poin Member                 = " + (member ? "10 poin" : "Maaf anda tidak mendapatkan poin") + "\n"
                + "Uang Bayar                  = Rp" + bayar + "\n"
                + "Kembalian                   = Rp" + (bayar - totalBayar) + "\n"
                + "----------------------------------------\n"
                + "Terima kasih telah berbelanja di UISI MART!"
            );
    }
        in.close();
             }
            }

    

