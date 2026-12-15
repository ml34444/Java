class Main {

  public static void main(String[] args) {
    (new Main()).init();
  }
  
  void print(Object o){System.out.println(o);}
  void printt(Object o){System.out.print(o);}

  void init(){
    
  }
/*
Challenge 1:
Suppose you are given a choice between getting 5 dollars verse getting a penny on day one that doubles every day.  How many days will it take for the a penny double every day take to get to or surpass $5?
*/

/*
Write a function allowance that solves how many days it takes.
*/

int allowance() {
        double money = 0.01;
        int days = 0;

        while (money < 5.00) {
            money = money * 2;
            days = days + 1;
        }
        return days;
    }

/*
Challenge 2:
Write a function addTwoNumbers that generates two random integers, then ask the user what is the sum of these two numbers.  Allow the user to keep try until they get it correct.
*/

void addTwoNumbers(int num1, int num2) {
        int correctAnswer = num1 + num2;
        System.out.println("What is " + num1 + " + " + num2 + "?");
        System.out.println("The correct answer is: " + correctAnswer);
    }

/*
Challenge 3:
Write a function GCF that accepts two integers, calculates and returns the GCF (greatest common facter) of the two integers.
*/

void GCF(int a, int b) {
        int gcf = 1;
        int smaller = a;
        if (b < a) {
            smaller = b;
        }
        
        for (int i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                gcf = i;
            }
        }
        return gcf;
    }
  
}

/*
Challenge 4:
Write a menu function called menu that allows a user to choose one of the three functions written above. Also include a choice to exit out.
Example:
Welcome Looney Tune's System
Select from the following choices:
1 - Allowance
2 - Addition game
3 - Calculate the GCF of two integers
4 - Exit Looney Tune System
*/

void LooneyTunesMenu {
     int allowance() {
        double money = 0.01;
        int days = 0;
        
        while (money < 5.00) {
            money = money * 2;
            days = days + 1;
        }
        return days;
    }

     int addTwoNumbers(int num1, int num2) {
        int correctAnswer = num1 + num2;
        System.out.println("What is " + num1 + " + " + num2 + "?");
        System.out.println("The correct answer is: " + correctAnswer);
    }

    int GCF(int a, int b) {
        int gcf = 1;
        int smaller = a;
        if (b < a) {
            smaller = b;
        }
        
        for (int i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                gcf = i;
            }
        }
        return gcf;
    }

    void menu(int choice) {
        System.out.println("Welcome Looney Tune's System");
        System.out.println("Select from the following choices:");
        System.out.println("1 - Allowance");
        System.out.println("2 - Addition game");
        System.out.println("3 - Calculate the GCF of two integers");
        System.out.println("4 - Exit Looney Tune System");
        System.out.println("You selected: " + choice);
        System.out.println("---------------------------");

        if (choice == 1) {
            int days = allowance();
            System.out.println("Days to reach $5: " + days);
        } 
        else if (choice == 2) {
            addTwoNumbers(int one, int two);
        } 
        else if (choice == 3) {
            int result = GCF(int three, int four);
            System.out.println("The GCF of " + three + " and " + four + " is: " + result);
        } 
        else if (choice == 4) {
            System.out.println("Goodbye!");
        } 
        else {
            System.out.println("Invalid choice. Please choose 1, 2, 3, or 4.");
        }
        System.out.println();
    }

/*
Bonus Challenge:
We want to create a rock paper scissors game.  The game is the user agains the computer.  You'll ask the user to choose 1 for rock, 2 for paper and 3 for scissor. So there will be three possible outcomes: draw, win, lose.

The rules are has follow:
If the player and the computer choose the same, it's a draw and play again.
Rock beats scissors
Rock loses against paper
Paper loses against scissors

rock paper scissor
*/

  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}