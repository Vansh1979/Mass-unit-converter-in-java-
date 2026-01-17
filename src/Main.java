import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;
        while(loop){
            System.out.println("NOTE : Only kg,lb,g,oz can be converted using this code.");
            System.out.print("enter the the weight you want to convert \"123(space)kg/pound(etc)\" : ");
            String weightIn = scanner.nextLine();
            weightIn = weightIn.toLowerCase();
            weightIn = weightIn.trim();
            if(weightIn.isEmpty()){
                System.out.println("you did not enter a value ");
                continue;
            }
            else if(!weightIn.contains(" ")){
                System.out.println("Please enter the weight in this format \"123(space)kg/pound(etc)\"");
                continue;
            }
            int index = weightIn.indexOf(" ");
            String unit = weightIn.substring(index+1,weightIn.length());
            double numbers = Double.parseDouble(weightIn.substring(0,index));
            double weight = numbers;
            switch (unit) {   // to convert the unit in kg
                case "kg":
                case "kilogram":
                    break;

                case "g":
                case "gram":
                    numbers = numbers / 1000;
                    break;

                case "lb":
                case "pound":
                    numbers = numbers / 2.2046226218;
                    break;

                case "oz":
                case "ounce":
                case "ounces":
                    numbers = numbers / 35.27396195;
                    break;

                default:
                    System.out.println("ERROR : invalid output");
                    return;
            }

            System.out.print("In what unit would you like to convert it into :");
            String convert = scanner.nextLine();
            double convertedNum;
            switch (convert.toLowerCase()) {

                case "kg":
                case "kilogram":
                    convertedNum = numbers;
                    break;

                case "lb":
                case "pound":
                    convertedNum= numbers*2.2046226218;
                    break;

                case "g":
                case "gram":
                    convertedNum= numbers*1000;
                    break;

                case "oz":
                case "ounce":
                case "ounces":
                    convertedNum= numbers*35.27396195;
                    break;

                default:
                    System.out.println("Invalid unit");
                    return;
            }

            System.out.printf("%f%s ---------->  %.2f%s \n",weight,unit,convertedNum,convert );
            System.out.print("Do you wish to continue (y/n) : ");
            String ans = scanner.nextLine();
            if(ans.equalsIgnoreCase("y")){
                continue;
            }
            else if (ans.equalsIgnoreCase("n")){
                loop = false;
                System.out.println("Exiting code.");
            }
        }



        scanner.close();
    }
}
