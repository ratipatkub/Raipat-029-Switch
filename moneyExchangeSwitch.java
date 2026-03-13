import java.util.Scanner;
public class moneyExchangeSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double resultThaiBaht;
        IO.print("Enter your money: ");
        int money = input.nextInt();

        IO.print("Enter choose your country To Exchange Money:Japan(j) or Vietnam(v): ");
        String country = input.next();

        final double RATE_VIETNAM = 0.0012;
        final double RATE_JAPAN = 0.20;

        // if(country.equals("j")){
        //  resultThaiBaht = money * RATE_JAPAN;
        // IO.print(money+" Yen = "+resultThaiBaht+ "Baht");
        // }else if (country.equals("v")){
        //      resultThaiBaht = money * RATE_VIETNAM;
        // IO.print(money+" VND = "+resultThaiBaht+ "Baht");
        // }else {
        //     IO.print("Your enter incorrect country");
        // }
        switch(country){
            case "j","J" : resultThaiBaht = money * RATE_JAPAN;
                       IO.print(money+" Yen = "+resultThaiBaht+ "Baht");
                       break;
            case "v","V" : resultThaiBaht = money * RATE_VIETNAM;
                    IO.print(money+" VND = "+resultThaiBaht+ "Baht");
                       break;
            default:   IO.print("Your enter incorrect country");         
        }
    }
}