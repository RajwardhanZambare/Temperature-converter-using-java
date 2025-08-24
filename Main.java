import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double celcius, kelvin, farenheit;
        byte choice;
        boolean exit = false;
        System.out.println("===Welcome to Temperature Converter===");
        while(true) {
            System.out.println("\nSelect choice-->");
            System.out.println("1.Degree celcius to Kelvin\n2.Degree celcius to farenheit\n3.Kelvin to Degree celcius\n4.Kelvin to farenheit\n5.Farenheit to Degree celcius\n6.Farenheit to Kelvin\n7.Exit");
            System.out.print("Enter choice = ");
            choice = scanner.nextByte();
            celcius = kelvin = farenheit =0;
            switch(choice){
                case 1:
                    System.out.print("Enter temperature in Degree celcius: ");
                    celcius = scanner.nextDouble();
                    kelvin = celcius + 273.15;
                    System.out.println(celcius + " DegreeCelcius = " + kelvin + " K\n");
                    break;
                case 2:
                    System.out.print("Enter temperature in Degree celcius: ");
                    celcius = scanner.nextDouble();
                    farenheit = (celcius *9/5) + 32;
                    System.out.println(celcius + " DegreeCelcius = " + farenheit + " F\n");
                    break;
                case 3:
                    System.out.print("Enter temperature in Kelvin: ");
                    kelvin = scanner.nextDouble();
                    celcius = kelvin - 273.15;
                    System.out.println(kelvin + " K = " + celcius + " DegreeCelcius\n");
                    break;
                case 4:
                    System.out.print("Enter temperature in Kelvin: ");
                    kelvin = scanner.nextDouble();
                    farenheit = (kelvin - 273.15) *9/5 +32;
                    System.out.println(kelvin + " K = " + farenheit + " F\n");
                    break;
                case 5:
                    System.out.print("Enter temperature in Farenheit: ");
                    farenheit = scanner.nextDouble();
                    celcius = (farenheit - 32) * 5/9;
                    System.out.println(farenheit + " F =" + celcius + " DegreeCelcius\n");
                    break;
                case 6:
                    System.out.print("Enter temperature in farenheit: ");
                    farenheit = scanner.nextDouble();
                    kelvin = (farenheit - 32) * 5/9 + 273.15;
                    System.out.println(farenheit + " F = " + kelvin + " K\n");
                    break;
                case 7:
                    System.out.println("===Program terminated succesfully===");
                    exit = true;
                    break;
                default:
                    System.out.println("Enter a valid choice (1 to 7)");
                    break;
            }
            if(exit == true){
                break;
            }
        }
    }
}
