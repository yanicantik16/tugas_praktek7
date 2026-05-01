// File: Main.java
public class Main {
    public static void main(String[] args) {
        StudentRegistration regis = new StudentRegistration();

        // Array data uji (Skenario: Sukses, Nama Kosong, Umur di bawah 16)
        String[] namaUji = {"Triyani vianny", "", "Andi"};
        int[] umurUji = {20, 19, 14};

        for (int i = 0; i < 3; i++) {
            try {
                System.out.println("Mencoba mendaftarkan: " + (namaUji[i].isEmpty() ? "(Kosong)" : namaUji[i]) + " | Umur: " + umurUji[i]);
                regis.register(namaUji[i], umurUji[i]);
                
            } catch (InvalidNameException e) {
                // Menangkap exception jika nama kosong
                System.err.println("Error: " + e.getMessage());
                
            } catch (InvalidAgeException e) {
                // Menangkap exception jika umur tidak sesuai
                System.err.println("Error: " + e.getMessage());
            }
            System.out.println("-----------------------------------");
        }
    }
}