package Day3;

public class Accessright {
    static void main() {
        int code=5;
        String view=(code & 1)!=0 ? "Yes":"No";
        String edit=(code & 2)!=0 ? "Yes":"No";
        String delete=(code & 4)!=0 ? "Yes":"No";

        System.out.println("Code :"+code+" ->view "+view+"|"+"Edit "+edit+"|"+"delete "+delete);
    }
}
