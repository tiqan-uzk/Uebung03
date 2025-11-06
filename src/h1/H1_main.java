package h1;

public class H1_main {

    public static void main(String[] args) {
        double guthaben = 1000;
        double monEingang = 0;

        int rating = 0;

        boolean warnhinweis = false;
        boolean negativ = false;

        if(guthaben < 0) {
            negativ = true;
            if(Math.abs(monEingang) >= Math.abs(guthaben)) {
                rating += 1;
            }else if(Math.abs(monEingang) < Math.abs(guthaben)) {
                rating -= 1;

                if(rating < 0) {
                    warnhinweis = true;
                }else  {
                    warnhinweis = false;
                }
            }
        }else if(guthaben > 0) {
            rating += 3;
            negativ = false;
            warnhinweis = false;
        }else if(guthaben == 0) {
            rating += 2;
            negativ = false;
            warnhinweis = false;
        }

//        System.out.println(guthaben);
//        System.out.println(monEingang);
//        System.out.println(rating);
//        System.out.println(negativ);
//        System.out.println(warnhinweis);


    }
}
