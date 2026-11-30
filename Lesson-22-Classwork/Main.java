class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  int[] convert (int [] celsius){
   int newArray = int[celsius.length];
   for (int i = 0; i < celsius.length-1;i++){
      newArray[i] = ((celsius * (9/5)) + 32);
   } 
   return newArray;
}

  void init(){
    /* Problem 1:

    In the init function, create an array of friends. */

    String[] friends = {"friend1", "friend2", "friend3"};


    /* Problem 2:

    Write a function convert that accepts an array of temperatures in celsius and converts each temperature to farhenheit and returns a new array with the convert temperatures.

    Use the CelsiusToFarhenheit function given to you.

    NOTE: to test this function, create an array temperatues in celsius which you will pass to test your new function.*/
    
  }

  

  double celsiusToFarhenheit(double c){
        return c*9/5+32;
  }
}