class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // Challenge1: Read in the file Original.txt and store it in a variable
   
    String txt = ("""
            According to legend, Ancient Rome was founded by the two brothers, and demigods, Romulus and Remus, on 21 April 753 BCE.
            The legend claims that in an argument over who would rule the city, Romulus killed Remus and named the city after himself.
            This story of the founding of Rome is the best known but it is not the only one.

            Other legends claim the city was named after a woman, Roma, who traveled with Aeneas and the other survivors from Troy.
            Upon landing on the banks of the Tiber River, Roma and the other women objected when the men wanted to move on.

            Early Rome
            Originally a small town on the banks of the Tiber, Rome grew in size and strength through trade.
            """);

    print(encode(txt));
    String code = encode(txt);
    print(decode(code));
        
  }
   // Challenge2: 
  //  Write the function encode that takes in a string
  //  and create a new string that using a caesar cipher 
  // by shifting all ascii values by 3.  Don't worry about
  // wrapping arount the alphabet.

  String encode(String txt) {
        String bld = "";

        for (int x = 0; x < txt.length(); x++) {
            char ch = txt.charAt(x);
            int ascii = (int) ch;

            if (ch == 'Z') {
                ascii = 68;
            }
            else if (ch == 'z') {
                ascii = 100;
            }
            else {
                ascii += 3;
            }

            bld += (char) ascii;
        }

        return bld;
    }


  // Challenge3: 
  //  Write the function decode that takes in a string
  //  and reverses what the function in chanllenge 2
  //  so that you get the original message.

  
  String decode(String txt) {
    String bld = "";

    for (int x = 0; x < txt.length(); x++) {
        char ch = txt.charAt(x);
        int ascii = (int) ch;

        if (ch == 'C') {
                ascii = 90;
            }
            else if (ch == 'c') {
                ascii = 122;
            }
            else {
                ascii -= 3;
            }

        bld += (char) ascii;
    }

    return bld;
}
}