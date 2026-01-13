import java.util.Scanner;

public class SistemPencarianNilaiMahasiswa {
    public static void main(String[] args) {
        int[] dataNilai = {60, 68, 75, 80, 82, 90, 95, 98};
        
        Scanner input = new Scanner(System.in);
        System.out.println("=== Sistem Pencarian Nilai Mahasiswa ===");
        System.out.print("Masukkan nilai yang ingin dicari: ");
        int target = input.nextInt();
        
        int low = 0;
        int high = dataNilai.length - 1;
        int langkah = 0;
        int indeksDitemukan = -1;
        boolean ditemukan = false;

        while (low <= high) {
            langkah++;
            int mid = low + (high - low) / 2; 

            if (dataNilai[mid] == target) {
                indeksDitemukan = mid;
                ditemukan = true;
                break; 
            } else if (dataNilai[mid] < target) {
                low = mid + 1; 
            } else {
                high = mid - 1; 
            }
        }

      
        System.out.println("---------------------------------------");
        System.out.println("Status          : " + (ditemukan ? "Ditemukan" : "Tidak Ditemukan"));
        System.out.println("Indeks ditemukan: " + (ditemukan ? indeksDitemukan : "Tidak ada"));
        System.out.println("Jumlah langkah  : " + langkah);
        System.out.println("---------------------------------------");
        
        input.close();
    }
}