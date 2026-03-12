package jasakirimkita;
public class JasaKirimKita {
    public static void main(String[] args) {
        System.out.println(" === SISTEM PENGIRIMAN PAKET - Jasa Kirim Kita === ");
        System.out.println("1. Tambah Pengiriman");
        System.out.println("2. Keluar");
        int input = 1;
        System.out.println("Pilih menu: ");
        if (input == 1 ) {
        System.out.println("");
        System.out.println("---Data Pengirim---");
        System.out.println("Nama : ");
        Pengirim();
        }
        System.out.println("");
        System.out.println("---Data Paket---");
        System.out.println("Harga paket/barang : ");
        System.out.println("Onkos Kirim Dasar : ");
        System.out.println("Jenis pengiriman[1. Regular / 2. Ekspres / 3.Sameday]");
        int opsi = 0;
        switch (opsi) {
            case 1:
                KirimRegular();
                System.out.println("Kirim Regular");
                break;
            case 2:
                KirimEkspres();
                System.out.println("Kirim Ekspres");
                break;
            case 3:
                KirimSameDay();
                System.out.println("Kirim Sameday");
                break;
            default:
                throw new AssertionError();
        }
        System.out.println("Pengiriman berhasil ditambahkan");
        System.out.println("");
    }

    private static void Pengirim() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void KirimRegular() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void KirimEkspres() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void KirimSameDay() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
