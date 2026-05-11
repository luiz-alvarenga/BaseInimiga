import java.util.Scanner;

public class BaseInimiga {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        if (scan.hasNextInt()) {
            int ds = scan.nextInt();
            int ys = scan.nextInt();
            int dm = scan.nextInt();
            int ym = scan.nextInt();

            for (int m = 1; m <= 5000; m++) {

                boolean guarda1NoPosto = (ds + m) % ys == 0;
                boolean guarda2NoPosto = (dm + m) % ym == 0;

                if (guarda1NoPosto && guarda2NoPosto) {
                    System.out.println(m);
                    break;
                }
            }
        }
        scan.close();

    }
}
