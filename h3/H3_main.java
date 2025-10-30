package h3;
public class H3_main {
public static void main(String[] args) {
    int i = 210; // beliebig setzen
        int j = 102; // beliebig setzen
        int k = -10; // Vorgabe

        // Ausdrücke:
        boolean expr1 = i > j;   // Ausdruck 1
        boolean expr2 = i > 200; // Ausdruck 2
        boolean expr3 = j > 100; // Ausdruck 3

        // Verschachteltes if gemäß Aufgabenfällen
        if (expr1) {
            if (expr2) {
                if (expr3) {
                    k = 3; // 1,2,3 wahr
                } else {
                    k = 2; // 1 und 2 wahr, 3 nicht wahr
                }
            } else { // expr2 nicht wahr
                if (!expr3) {
                    k = 1; // 1 wahr, 2 und 3 nicht wahr
                }
                // sonst bleibt k = -10
            }
        } else { // expr1 nicht wahr
            if (!expr2 && !expr3) {
                k = 4; // alle drei nicht wahr
            }
            // sonst bleibt k = -10
        }

        System.out.println("i=" + i + ", j=" + j + ", k=" + k);
}
}
