import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner tangentbord = new Scanner(System.in);

        String[] rotfrukter = {"morot", "potatis", "rödbetor", "Kålrot"};
        int poäng = 0;

        for (int i = 1; i <= 3; i++) 
        {
        System.out.print("Ange en rotfrukt:");
        String Gissning = tangentbord.nextLine();

        for (String rotfrukt : rotfrukter) {
            if (Gissning.equalsIgnoreCase(rotfrukt)) {
                System.out.println("Rätt gissat!");
                poäng++;
            }
        }
        }
        System.out.println("Du fick " + poäng + " av 3 möjliga poäng.");
        tangentbord.close();
    }
}
