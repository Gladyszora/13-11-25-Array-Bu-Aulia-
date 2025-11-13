public class ArrayMultiDimensi {
    public static void main(String[] args) {
        String nama[] = { "Ani", "Dina", "Bara" };
        System.out.println(nama[1]);

        String namaXR5[][] = {
                { "Ani", "Perempuan", "Menangis" },
                { "Dina", "Perempuan", "Mengoding" },
                { "Bara", "Laki-Laki", "Basket" },
                { "Helmi", "Laki-Laki", "Bermain" },
        };
        System.out.println(namaXR5[2][1]);

        int MatriksA[][] = {
                { 2, 3, 6, 8 },
                { 4, 1, 7, 6 }
        };

        int MatriksB[][] = {
                { 3, 4, 9, 2 },
                { 0, 8, 7, 8 }
        };

        int baris=4,kolom=3;
        int buatArray[][]=new int [baris][kolom];

         
        for (int i = 0; i < MatriksA.length; i++) {
            for (int j = 0; j < MatriksA[i].length; j++)
                System.out.println(MatriksA[i][j] + " ");
        }
        System.out.println();

        for (int i = 0; i < MatriksB.length; i++) {
            for (int j = 0; j < MatriksA[i].length; j++)
                System.out.println(MatriksA[i][j] + " ");
        }
        System.out.println();

        System.out.println("Penjumlahan Matriks A+B");
        for (int i = 0; i < MatriksA.length; i++) {
            for (int j = 0; j < MatriksA[i].length; j++)
                System.out.println(MatriksA[i][j] + " ");
        }
        System.out.println();
    }
}