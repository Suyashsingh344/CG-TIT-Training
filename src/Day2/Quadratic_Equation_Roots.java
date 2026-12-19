package Day2;

public class Quadratic_Equation_Roots {
    static void main() {
        double a = 1, b = -5, c = 6;
        double D = (b * b) - (4 * a * c);

                System.out.printf("Discriminant: %.2f | ", D);

                if (D > 0) {
                    double root1 = (-b + Math.sqrt(D)) / (2 * a);
                    double root2 = (-b - Math.sqrt(D)) / (2 * a);

                    System.out.println("Nature: Two Real Roots");

                    System.out.printf("Root 1: %.2f | Root 2: %.2f",
                            root1, root2);

                } else if (D == 0) {
                    double root = -b / (2 * a);

                    System.out.println("Nature: One Repeated Real Root");
                    System.out.printf("Root: %.2f", root);

                } else {
                    System.out.println("Nature: Complex (No Real Roots)");
                }
            }
        }


