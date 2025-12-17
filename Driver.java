public class Driver {

    public static void main(String[] args) {

        HourlyApplicant h1 = new HourlyApplicant("Abel", "Tesfaye", "847392", 20, 40);
        HourlyApplicant h2 = new HourlyApplicant("Mekdes", "Alemu", "563918", 18, 35);
        HourlyApplicant h3 = new HourlyApplicant("Dawit", "Bekele", "729405", 22, 30);

        CommissionApplicant c1 = new CommissionApplicant("Selam", "Kebede", "918274", 5200, 0.10);
        CommissionApplicant c2 = new CommissionApplicant("Yonatan", "Gebru", "640583", 7100, 0.12);
        CommissionApplicant c3 = new CommissionApplicant("Hanna", "Tadesse", "382916", 4300, 0.08);

        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
