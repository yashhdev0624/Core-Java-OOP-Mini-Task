//Methods in Java 
public class Calculator{
    //Instance methods
    public int add (int a, int b){
        return a+b;
    }

    //static methods
    public static int multiply(int a, int b){
        return a*b;
    }
    public static void main(String[] args){


    //Calling a static method directly via the class
        int product= Calculator.multiply(4,5);

    // calling an instance method requires creatingan object first

 Calculator calc= new Calculator();
 int sum = calc.add(4,5);

 System.out.println("Product:"+ product); //20
 System.out.println("Sum: " + sum); 
    }

}
