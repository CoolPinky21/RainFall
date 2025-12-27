/*
  Ashley Palmer
June 2025
Chapter 7
*/
import java.util.*;
public class RainFall{
   static double[] months = new double[12];
   static String[] theMonths = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
   public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      
      int monthCount = 1;
      double currentMonth;
      
      for(int i = 0; i < months.length; i++){
         System.out.printf("%d: ", monthCount);
         currentMonth = scanner.nextDouble();
         while (currentMonth < 0){
            System.out.println("Can not have a negative number");
            System.out.printf("%d: ", monthCount);
            currentMonth = scanner.nextDouble();
         }
         months[i] = currentMonth;
         monthCount += 1;   
      }
      System.out.println("Total rainfall: " + sum());
      System.out.println("Average rainfall: " +average());
      System.out.println("Month with most rainfall: " +max());
      System.out.println("Month with least rainfall: " + min());
      scanner.close();
   }
   public static double sum(){
      double sum = 0;
      for(int i =0; i < months.length; i++){
         sum += months[i];
      }
      return sum;
   }
   public static double average(){
      double sum = 0;
      for(int i =0; i < months.length; i++){
         sum += months[i];
      }
      double average = sum/ months.length;
      return average;
   
   }
   public static String max(){
      double max = months[0];
      int check = 0;
      for(int i=1; i < months.length; i++){
         if (max < months[i]){
            max = months[i];
            check = i;
         }
      }
      return theMonths[check];
   }
   public static String min(){
      double min = months[0];
      int check = 0;
      for(int i=1; i < months.length; i++){
         if (min > months[i]){
            
            min = months[i];
            check = i;
         }   
      }
      return theMonths[check];
   }
   
}