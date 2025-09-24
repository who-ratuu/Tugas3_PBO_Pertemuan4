public class MatematikaBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih m = new MatematikaCanggih("24123456789", "Ratuubf");

        System.out.println("NIM  : " + m.nim);
        System.out.println("Nama : " + m.nama);
        System.out.println("-------------------------");

        System.out.println(m.pertambahan(12.5, 28.7, 14.2));
        System.out.println(m.pertambahan(12.6, 28, 14));
        System.out.println(m.pertambahan(23, 34.5));
        System.out.println(m.pertambahan(3.4, 9));
        System.out.println(m.pengurangan(100, 45));
        System.out.println(m.perkalian(5, 4));
        System.out.println(m.pembagian(20, 4));
        System.out.println(m.modulus(20, 3));
    }
}
