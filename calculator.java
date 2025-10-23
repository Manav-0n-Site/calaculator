import java .util.*;
public class calculator
{
    public static void main(String args[])
    {
    Scanner scan = new Scanner(System.in);
    int out;
    do
      {

        System.out.println("");
        System.out.println("");
        System.out.println("");
        
        
                             System.out.println("********************* welcome to M.S. calculator *********************");
                             System.out.println("");
                             System.out.println("");
        
                       System.out.println("____________________MAIN MENU_________________");
                       System.out.println("");
                       System.out.println("");
        System.out.println("press 1:   converter1  (ltr => ml converter)");
        System.out.println("press 2:   converter2 (speed distance calculator)");
        System.out.println("press 3:   converter3 (min => sec calculator)");
        System.out.println("press 4:   converter4 (area calculator)");
        System.out.println("press 5:   converter5 (perimeter calculator )");
        System.out.println("press 6:   converter6 (actual calculator)");
        System.out.println("press 7:   converter7 (decimal to binary converter)");
        System.out.println("press 8:   converter8 (under development)");
        System.out.println("press 9:   converter9 (days months converter)");
        System.out.println("press 10:  converter10 (finding sin cos value)");
        System.out.println("press 11:  converter11 (to play game)");
        System.out.println("press 12:  converter12(to make a menu table)");
        System.out.println("");
        
        System.out.println("enter a number from the above list mentioned :)");
        int number = scan.nextInt();
        System.out.println("");
        
        switch(number)
        {
            case 1://ml to ltr converter
                int input;//
                do
                {
                    
            System.out.println("********************* welcome to ml to ltr conveter *****************************");
             System.out.println(" ");
                    
                    
                    
            System.out.println("enter a number you want to convert");
            int n= scan.nextInt();
            System.out.println("");
            
            System.out.println("(ltr) => (ml)    pressss 1");
            System.out.println("(ml) => (ltr)    pressss 2");
            System.out.println("(kg) => (mg)     pressss 3");
            System.out.println("(mg) => (kg)     pressss 4");
            System.out.println("(ft) => (inch)   pressss 5");
            System.out.println("(inch) => (ft)   pressss 6");
            System.out.println("");
            
            int manav = scan.nextInt();
            
            double converter;
            switch(manav)
            {
                case 1:
                    converter = n*1000;
                    System.out.println(converter+"ml");
                    System.out.println("");
                    break;
                    
                case 2:
                    converter = n/1000;
                    System.out.println(converter+"ltr");
                    System.out.println("");
                    break;
                    
                case 3:
                    converter = n*1000;
                    System.out.println(converter+"mg");
                    System.out.println("");
                    break;
                    
                case 4:
                    converter = n/1000;
                    System.out.println(converter+"kg");
                    System.out.println("");
                    break;
                    
                case 5:
                    converter = n*12;
                    System.out.println(converter+"inch");
                    System.out.println("");
                    break;
                    
                case 6:
                    converter = n/12;
                    System.out.println(converter+"ft");
                    System.out.println("");
                    break;
                    
                    default:
                        System.out.println("invalid input..........please try again:)");
                        System.out.println("");
                        return;
                        
            }
            System.out.println("press (1) for further conversions else press (0) for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        break;
                
        
        case 2://speed distance calculator
            do
            {
                
                 System.out.println("****************** welcome to speed distance calculator ****************");
                 System.out.println(" ");
                
                
                
            System.out.println("enter the distance you recieved");
            double d = scan.nextDouble();
            System.out.println("");
            
            System.out.println("enter the speed you recieved");
            double s = scan.nextDouble();
            System.out.println("");
            
            System.out.println("enter the time you got");
            double t = scan.nextDouble();
            System.out.println("");
            
            System.out.println("press :1 for finding speed");
            System.out.println("press :2 for finding distance");
            System.out.println("press :3 for finding time");
            System.out.println("");
            
            int data = scan.nextInt();
            
            switch(data)
            {
                case 1:
                    s = d/t;
                    System.out.println(s+"m/s");
                    System.out.println("");
                    break;
                    
                case 2:
                    d = s*t;
                    System.out.println(d+"m");
                    System.out.println("");
                    break;
                    
                case 3:
                    t = s/d;
                    System.out.println(t+"sec");
                    System.out.println("");
                    break;
                    
                    default:
                        System.out.println("invalid input .............please try again:)");
                        System.out.println("");
                        return;
                    
            }
            System.out.println("press (1) for further continuation else press (0) for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        break;
        
        case 3:// min to sec converter
            do
            {
                
                     System.out.println("************* welcome to min to sec convrter *************");
                      System.out.println(" ");
                
                
                
            System.out.println("enter a number which you want to convert");
            int n = scan.nextInt();
            System.out.println("");
            double hour;
            double min;
            double sec;
            
            System.out.println("press 1: min => sec");
            System.out.println("press 2: sec => min");
            System.out.println("press 3: hour => min");
            System.out.println("press 4: min => hour");
            System.out.println("press 5: hour => sec");
            System.out.println("press 6; sec => hour");
            System.out.println("");
            
            int num = scan.nextInt();
            
            switch(num)
            {
                case 1:
                    sec = n*60;
                    System.out.println(sec+"sec");
                    System.out.println("");
                    break;
                    
                case 2:
                    min = n/60;
                    System.out.println(min +"min");
                    System.out.println("");
                    break;
                    
                case 3:
                    hour = n*60;
                    System.out.println(hour +"hour");
                    System.out.println("");
                    break;
                    
                case 4:
                    min = n/60;
                    System.out.println(min+"min");
                    System.out.println("");
                    break;
                    
                case 5:
                    sec = n*360;
                    System.out.println(sec+"sec");
                    System.out.println("");
                    break;
                    
                case 6:
                    hour = n/360;
                    System.out.println(hour+"hour");
                    System.out.println("");
                    break;
                    
                    default:
                        System.out.println("invalid input............please try again:)");
                        System.out.println("");
                        return;
                        
                    
                    
            }
            System.out.println("enter 1 for continur else press 0 for main menu");
            input = scan.nextInt();
        }
        while(input==1);
        break;
        
        case 4://area calculator
            do
            {
                
                     System.out.println("************* welcome to area calculator ***************");
                      System.out.println(" ");
                
                
                
            System.out.println("enter the length of the structure");
            double l = scan.nextDouble();
            System.out.println("enter the breadth of the structure");
            double b = scan.nextDouble();
            System.out.println("enter the height of the structure");
            double h = scan.nextDouble();
            System.out.println("");
            
            System.out.println("enter 1 for finding the area of rectangle");
            System.out.println("enter 2 for finding the area of sruare");
            System.out.println("enter 3 for finding the area of cube");
            System.out.println("");
            
            
            int suhana = scan.nextInt();
            
            double area;
            
            switch(suhana)
            {
                
              case 1:
                area = (l*b);
                break;
                    
              case 2:
                area = l*l;
                break;
                    
            case 3:
                area = 6*(l*l);
                break;
            
                
                default:
                    System.out.println("invalid input............please try again:)");
                    System.out.println("");
                    return;
            }
            System.out.println("the area will be:"+ area);
            System.out.println("");
            System.out.println("enter (1) for further input else enter (0) for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        break;
         
        case 5://perimeter calculator
            do
            {
                
                System.out.println("***************** welcome to the perimeter calculator *****************");
                 System.out.println(" ");
                
                
            System.out.println("enter the length of the structure");
            double l = scan.nextDouble();
            System.out.println("enter the braedth of the structure");
            double b = scan.nextDouble();
            System.out.println("enter the height of the structre");
            double h = scan.nextDouble();
            System.out.println("enter the radis of the structure");
            double r = scan.nextDouble();
            System.out.println("");
             
            System.out.println("press 1: perimeter of the rectangle");
            System.out.println("press 2: perimeter of the square");
            System.out.println("press 3: perimeter of the cube ");
            System.out.println("press 4: perimeter of the cylinder");
            System.out.println("press 5: perimeter of the cuboid");
            System.out.println("");
            
            int collection = scan.nextInt();
            
            double perimeter;
            switch(collection)
            {
                case 1:
                    perimeter = 2*(l+b);
                    break;
                    
                case 2:
                    perimeter = l*l;
                    break;
                    
                case 3:
                    perimeter = 6*(l*l);
                    break;
                    
                case 4:
                    perimeter = l*b*h;
                    break;
                    
                case 5:
                    perimeter = 2*(l+b);
                    break;
                 
                  default:
                      System.out.println("invalid input...............please try again");
                      System.out.println("");
                      return;

            }
            System.out.println("the perimeter is:"+ perimeter);
            System.out.println("");
            System.out.println("press (1) for the further calculation  else (0) for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1); 
        break;
        
        case 6:// actual calculator
            do
            {
                
                System.out.println("********************* welcome to the actual calculator ********************");
                 System.out.println(" ");
                
              
            System.out.println("enter the first operand");
            double num1 = scan.nextDouble();
            
            System.out.println("enter te operations you want");
            char operator = scan.next().charAt(0);
            
            System.out.println("enter the second operand");
            double num2 = scan.nextDouble();
            System.out.println("");
            
            double result;
            switch(operator)
            {
                case '+':
                    result = num1+num2;
                    break;
                    
                case '-':
                    result = num1-num2;
                    break;
                    
                case '*':
                    result = num1*num2;
                    break;
                    
                case '/':
                    result = num1/num2;
                    break;
                    
                case '%':
                    result = num1%num2;
                    break;
                    
                    default:
                        System.out.println("invalid operator.............please try again:)");
                        System.out.println("");
                        return;
                        
            }
            System.out.println("the result is "+ result);
            System.out.println("");
            System.out.println("press (1) for the further calculation , presss (0) for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        break;
        
        case 7://decimal to binary converter
        do{
                 System.out.println("************** welcome to decimal to binary converter ***************");
                  System.out.println(" ");
            
            
            System.out.println("press 1: decimal to binary converter");
            System.out.println("press 2: binary to decimal converter");
            
            System.out.println("press digit mention above");
            int press = scan.nextInt();
            System.out.println("");
            
            switch(press)
            {
                case 1:
                    System.out.println("enter the deciaml number you want to convert");
                    int decimalnumber = scan.nextInt();
                    
                    String binary = Integer.toBinaryString(decimalnumber);
                    
                    System.out.println("the decimal to binary conversion is "+ binary);
                    break;
                    
                case 2:
                    System.out.println("enter the binary number you want to convert");
                    String binary1 = scan.nextLine();
                    
                    try
                    {
                       int decimal = Integer.parseInt(binary1, 2);
                       System.out.println("decimal number is"+ decimal);
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("invalid entry...please try again");
                    }
                    break;
                    
                    
                    default:
                        System.out.println("invalid input ...please try again :)");
                        System.out.println("");
                        return;
                    
            }
            System.out.println("enter 1 for continuation else enter 0 for main menu");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        break;
        
        case 8:
        do
        {
           System.out.println("*************** welcome to the string to binary converter ******************");
            System.out.println(" ");
           System.out.println("enter 1: string to binary converter");
           System.out.println("enter 2: binary to string converter");
           System.out.println("");
           
           System.out.println("enter one of the number from the above ");
           int enter = scan.nextInt();
           System.out.println("");
           
           switch(enter)
           {
               case 1:

                   
                   StringBuilder binaryResult = new StringBuilder();
                   
                   System.out.println("enter the string you want to convert");
                   String input1 = scan.nextLine();
                   for(char c: input1.toCharArray())
                   {
                       String binaryChar = String.format("%8s",Integer.toBinaryString(c)).replace(' ', '0');
                       binaryResult.append(binaryChar).append(" ");
                   }
                   System.out.println("Binary representation: " + binaryResult.toString().trim());
                   break;
                   
               case 2:
                   System.out.println("enter binary code to convert it into a string");
                   String binaryInput = scan.nextLine();
                   
                   String[] binaryBlocks = binaryInput.split(" ");
                   StringBuilder output = new StringBuilder();

                   for (String binary : binaryBlocks)
                   {
                     try 
                      {
                         int charCode = Integer.parseInt(binary, 2);
                         output.append((char) charCode);
                      } 
                      catch (NumberFormatException e)
                     {
                         System.out.println("Invalid binary code: " + binary);
                         return;
                     }
                   }
                   
                   System.out.println("Decoded string: " + output.toString());
                   break;
                   
           }
           System.out.println("enter 1 for continue else enter 0 for main menu");
           input = scan.nextInt();
           System.out.println("");
        }
        while(input==1);  
        break;
        
        case 9://calacultion of days weeks and months and hours
        do
        {
                   System.out.println("**************** welcome to days months converter ****************");
                    System.out.println(" ");
           
           
           System.out.println("press 1: years => months");
           System.out.println("press 2: months => weeks");
           System.out.println("press 3: weeks => days");
           System.out.println("press 4: days => hours");
           System.out.println("press 5: months => years");
           System.out.println("press 6: weeks  => months");
           System.out.println("press 7: days   => weeks");
           System.out.println("press 8: hours => days");
           System.out.println("");
           
           System.out.println("enter numbers mention above");
           int n = scan.nextInt();
           System.out.println("");
           switch(n)
           {
               case 1:
                   
                   System.out.println("enter the no of years");
                   double yrs = scan.nextDouble();
                   double t = yrs*12;
                   
                   System.out.println(" the total number of months in " + yrs + "  years is " + t);
                   break;
                   
               case 2: 
                   System.out.println("enter the no of months");
                   double months = scan.nextDouble();
                   double g = months*4.34524;
                   
                   System.out.println(" the total no weeks i " + months + " months is " + g);
                   break;
                   
               case 3:
                   System.out.println("enter the no of weeks");
                   double weeks = scan.nextDouble();
                   double m = weeks*7;
                   
                   System.out.println(" the total no days in a " + weeks + " weeks is " + m);
                   break;
                
               case 4:
                   System.out.println("enter the no of day");
                   double days = scan.nextDouble();
                   double k = days*24.0;
                   
                   System.out.println(" the total no hours in " +  days + " days is " + k );
                   break;
                   
                case 5:
                    System.out.println(" enter the total no of months ");
                    double totalmonths = scan.nextDouble();
                    
                    double years = totalmonths / 12;
                    double remainingMonths = totalmonths % 12;
                    
                    
                    System.out.println(totalmonths + " months is equivalent to " + years + " year(s) and " + remainingMonths + " month(s).");
                    break;
                    
               case 6:
                   System.out.println("enter the total no of weeks");
                   double totalweeks = scan.nextDouble();
                   
                   double months4 = totalweeks / 4.34524;
                   double remainingweeks = totalweeks % 4.34524;
                   
                   System.out.println(totalweeks + "weeks equivalent to" + months4 + "month(s) and" + remainingweeks + "week(s)");
                   break;
                   
                case 7:
                    System.out.println("enter the total no of days");
                    double totaldays = scan.nextDouble();
                    
                    double weeks4 = totaldays / 7;
                    double remainingdays = totaldays % 7;
                    
                    System.out.println(totaldays + " days equivalent to " + weeks4 + " day(s) and " + remainingdays + " day(s)");
                    break;
                    
                case 8:
                    System.out.println("enter the total no of hours");
                    double totalhours = scan.nextInt();
                    
                    double days4 = totalhours / 24;
                    double remaininghours = totalhours % 24;
                    
                    System.out.println(totalhours + " hours equivalent to " + days4 + " day(s) and " + remaininghours + " hour(s)");
                    break;
                   
                   default:
                       System.out.println("invalid input...........please try again :)");
                       System.out.println("");
                       return;
           }
           System.out.println("enter 1 for further calcultion or press 0 for main menu");
           input = scan.nextInt();
           System.out.println("");
        }
        while(input==1);
        break;
        
        case 10:
        do
        {
                 System.out.println("******* welcome to the trignometric functions values ******** ");
            System.out.println("");
            System.out.println("press 1: sin");
            System.out.println("press 2: cos");
            System.out.println("press 3: tan");
            System.out.println("press 4: cot ");
            System.out.println("press 5: sec");
            System.out.println("press 6: cosec");
            System.out.println("");
            
            System.out.println("enter a number from above list mentioned");
            int n = scan.nextInt();
            System.out.println("");
            
            switch(n)
            {
                case 1:
                    System.out.println("enter the degree you want to convert");
                    double degree = scan.nextDouble();
                    System.out.println("");
                    System.out.println("sin "+(degree));
                    System.out.println("");
                    
                    double radians = Math.toRadians(degree);
                    
                    double sine = Math.sin(radians);
                    System.out.println("sin "+ degree +" is "+ sine);
                    break;
                    
                case 2:
                    System.out.println("enter the degree you want to convert");
                    double degree1 = scan.nextDouble();
                    System.out.println("");
                    System.out.println("cos "+(degree1));
                    System.out.println("");
                    
                    double rad = Math.toRadians(degree1);
                    
                    double cosine =  Math.cos(rad);
                    System.out.println("cos "+ degree1 + "is"+ cosine);
                    System.out.println("");
                    break;
                    
                case 3:
                    System.out.println("enter the degree you want to convert");
                    double deg1 = scan.nextDouble();
                    
                    double rad1 = Math.toRadians(deg1);
                    double tangent = Math.tan(rad1);
                    System.out.println("tangent of " + deg1 + "degrees is: " + tangent);
                    break;
                    
                case 4:
                    System.out.println("enter the degree you want to convert");
                    double deg2 = scan.nextDouble();
                    
                    double rad2 = Math.toRadians(deg2);
                    
                    double tan = Math.tan(rad2);
                    
                    Double cot = (tan != 0) ? 1.0 / tan : null;
                    
                    System.out.println("Cotangent (cot): " + (cot != null ? cot : "undefined"));
                    break;
                
                case 5:
                    System.out.println("enter the degree ypu want to convert");
                    double deg3 = scan.nextDouble();
                    
                    double rad3 = Math.toRadians(deg3);
                    
                    double cos = Math.cos(rad3);
                    
                    Double sec = (cos != 0) ? 1.0 / cos : null;
                    System.out.println("Secant (sec): " + (sec != null ? sec : "undefined"));
                    break;
                    
                case 6:
                    System.out.println("enter the degree you want to convert");
                    double deg4 = scan.nextDouble();
                    
                    double rad4 = Math.toRadians(deg4);
                    
                    double sin = Math.sin(rad4);
                    
                    Double cosec = (sin != 0) ? 1.0 / sin : null;
                    System.out.println("Cosecant (cosec): " + (cosec != null ? cosec : "undefined"));
                    break;
                    
                    default:
                        System.out.println("invalid input ...............please try again :)");
                        System.out.println("");
                        return;
                
            }
            System.out.println("enter(1) for continue else (0) for main menu ");
            input = scan.nextInt();
            System.out.println("");
        }
        while(input==1);
        System.out.println("invalid input..........please try again");
        System.out.println("");
        break;

        
            
            
    }
    System.out.println("enter(1)to shift to other converter or calculator else enter (0) for exit....... ");
    out = scan.nextInt();
    System.out.println("");
    }
    while(out==1);
    System.out.println("thank you for using my calculator :)");
}
}