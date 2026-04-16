public class main {
    public static void main(String[] args) {

        nilaiMahasiswa[] mhs = {
                new nilaiMahasiswa("1102020", "Budi", 80),
                new nilaiMahasiswa("1102021", "Aris", 79),
                new nilaiMahasiswa("1102022", "Fahmi", 90),
                new nilaiMahasiswa("1102023", "Cahyo", 50)
        };

        int total = 0;
        int lulus = 0, tidakLulus = 0;
        int countA = 0, countB = 0, countC = 0, countD = 0, countE = 0;

        String namaLulus = "";
        String namaTidak = "";
        String namaA = "", namaB = "", namaD = "";

        // Tampilkan data
        for (nilaiMahasiswa m : mhs) {
            m.tampil();
            total += m.getNilai();

            char g = m.getGrade();

            if (g == 'A' || g == 'B' || g == 'C') {
                lulus++;
                namaLulus += m.getNama() + ", ";
            } else {
                tidakLulus++;
                namaTidak += m.getNama() + ", ";
            }

            switch (g) {
                case 'A':
                    countA++;
                    namaA += m.getNama() + ", ";
                    break;
                case 'B':
                    countB++;
                    namaB += m.getNama() + ", ";
                    break;
                case 'C':
                    countC++;
                    break;
                case 'D':
                    countD++;
                    namaD += m.getNama() + ", ";
                    break;
                case 'E':
                    countE++;
                    break;
            }
        }

        double rata = (double) total / mhs.length;

        // Output akhir (format mirip soal)
        System.out.println("Jumlah Mahasiswa : " + mhs.length);
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulus + " yaitu " + namaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulus + " yaitu " + namaTidak);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + countA + " yaitu " + namaA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + countB + " yaitu " + namaB);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + countD + " yaitu " + namaD);
        System.out.println("Rata-rata nilai mahasiswa adalah 80+79+90+50 / 4: " + total + " / " + mhs.length + " = " + rata);
    }
}