class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  /* Problem 1:

  In the init function, create an array of friends. */

  void init(){
    String[] friends = {"David","Lucy","Rebecca","Adam"};

    double[] tempC = {-4.5,0,23,34,5,10};

    double[] tempF = convert(tempC);
    
    
  }

  /* Problem 2:

  Write a function convert that accepts an array of temperatures in celsius and converts each temperature to farhenheit and returns a new array with the convert temperatures.

  Use the CelsiusToFarhenheit function given to you.

  NOTE: to test this function, create an array temperatues in celsius which you will pass to test your new function. */

  double[] convert(double[] temp){
  
    double[] farhen = new double[temp.length];
    for(int x=0; x<=temp.length-1;x++){
      farhen[x] = celsiusToFarhenheit(temp[x]);
    }
    return farhen;
  }

  double celsiusToFarhenheit(double c){
        return c*9/5+32;
  }
}