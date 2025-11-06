package h3;

public class H3_main {

    public static void main(String[] args) {
        int max = 5;
        int fix = 2;
        int wartend = 12;

        boolean istVoll = false;

        if (fix < max && wartend > 0) {
            int freiePlaetze = max - fix;

            if (wartend <= freiePlaetze) {
                fix += wartend;
                wartend = 0;
            } else {
                fix += freiePlaetze;
                wartend -= freiePlaetze;
            }
        }

        if (fix == max) {
            istVoll = true;
        } else {
            istVoll = false;
        }

//        System.out.println(fix);
//        System.out.println(wartend);
//        System.out.println(istVoll);
    }

}
