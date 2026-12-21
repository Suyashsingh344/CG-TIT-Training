package Day3;

public class smart {


        public static void main(String[] args) {

            char season = 'S';
            int temp = 26;

            if (season == 'S') {

                if (temp > 28) {
                    System.out.println("Mode: High Cool");
                }
                else if (temp >= 23 && temp <= 28) {
                    System.out.println("Mode: Eco Cool");
                }
                else {
                    System.out.println("Mode: Fan Only");
                }

            }
            else if (season == 'W') {

                if (temp < 16) {
                    System.out.println("Mode: High Heat");
                }
                else if (temp >= 16 && temp <= 22) {
                    System.out.println("Mode: Eco Heat");
                }
                else {
                    System.out.println("Mode: Fan Only");
                }

            }

            System.out.println("Season: " +
                    (season == 'S' ? "Summer" : "Winter")
                    + " | Temp: " + temp + " C");
        }
    }


