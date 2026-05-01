public class StudentRegistration {
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {
        // Validasi Nama
        if (nama.isEmpty()) {
            // Memberikan pesan error jika nama kosong
           throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // Validasi Umur
        if (umur < 16 || umur > 60) {
            // Memberikan pesan error jika umur tidak masuk rentang 16-60
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Jika semua validasi lolos
        System.out.println("Pendaftaran Mahasiswa [" + nama + "] Berhasil!");
    }
}
