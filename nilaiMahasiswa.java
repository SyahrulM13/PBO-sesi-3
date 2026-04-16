public class nilaiMahasiswa extends dataMahasiswa {
    private int nilai;
    private char grade;

    public nilaiMahasiswa(String nim, String nama, int nilai) {
        super(nim, nama);
        this.nilai = nilai;
        this.grade = hitungGrade();
    }

    private char hitungGrade() {
        if (nilai >= 80 && nilai <= 100)
            return 'A';
        else if (nilai >= 70)
            return 'B';
        else if (nilai >= 60)
            return 'C';
        else if (nilai >= 50)
            return 'D';
        else
            return 'E';
    }

    public int getNilai() {
        return nilai;
    }

    public char getGrade() {
        return grade;
    }

    public String getNama() {
        return nama;
    }

    public void tampil() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Grade: " + grade);
        System.out.println("=======================================");
    }
}