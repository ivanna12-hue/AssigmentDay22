public class Asses22 {
    public static void main(String[] args) {
        int angka = 20;
        if (angka > 10) {
            System.out.println("Angka lebih besar dari 10");

            // Pernyataan if bersarang (nested if)
            if (angka > 5) {
                System.out.println("Angka lebih besar dari 5");
                if (angka < 20) {
                    System.out.println("Angka juga kurang dari 20");
                } else {
                    System.out.println("Angka lebih besar atau sama dengan 20");
                }
            } else {
                System.out.println("Angka kurang dari atau sama dengan 5");
            }

        }
    }
}