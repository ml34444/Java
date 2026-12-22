
class Main {

    public static void main(String[] args) {
        (new Main()).init();
    }

    String EncryptOne(String txt) {
        String bld = "";

        for (int x = 0; x < txt.length(); x++) {
            char ch = txt.charAt(x);

            if (ch == 'A') {
                bld += "A1";
            } else if (ch == 'B') {
                bld += "A2";
            } else if (ch == 'C') {
                bld += "A3";
            } else if (ch == 'D') {
                bld += "A4";
            } else if (ch == 'E') {
                bld += "A5";
            } else if (ch == 'F') {
                bld += "A6";
            } else if (ch == 'G') {
                bld += "A7";
            } else if (ch == 'H') {
                bld += "A8";
            } else if (ch == 'I') {
                bld += "B1";
            } else if (ch == 'J') {
                bld += "B2";
            } else if (ch == 'K') {
                bld += "B3";
            } else if (ch == 'L') {
                bld += "B4";
            } else if (ch == 'M') {
                bld += "B5";
            } else if (ch == 'N') {
                bld += "B6";
            } else if (ch == 'O') {
                bld += "B7";
            } else if (ch == 'P') {
                bld += "B8";
            } else if (ch == 'Q') {
                bld += "C1";
            } else if (ch == 'R') {
                bld += "C2";
            } else if (ch == 'S') {
                bld += "C3";
            } else if (ch == 'T') {
                bld += "C4";
            } else if (ch == 'U') {
                bld += "C5";
            } else if (ch == 'V') {
                bld += "C6";
            } else if (ch == 'W') {
                bld += "C7";
            } else if (ch == 'X') {
                bld += "C8";
            } else if (ch == 'Y') {
                bld += "D1";
            } else if (ch == 'Z') {
                bld += "D2";
            } else if (ch == 'a') {
                bld += "D3";
            } else if (ch == 'b') {
                bld += "D4";
            } else if (ch == 'c') {
                bld += "D5";
            } else if (ch == 'd') {
                bld += "D6";
            } else if (ch == 'e') {
                bld += "D7";
            } else if (ch == 'f') {
                bld += "D8";
            } else if (ch == 'g') {
                bld += "E1";
            } else if (ch == 'h') {
                bld += "E2";
            } else if (ch == 'i') {
                bld += "E3";
            } else if (ch == 'j') {
                bld += "E4";
            } else if (ch == 'k') {
                bld += "E5";
            } else if (ch == 'l') {
                bld += "E6";
            } else if (ch == 'm') {
                bld += "E7";
            } else if (ch == 'n') {
                bld += "E8";
            } else if (ch == 'o') {
                bld += "F1";
            } else if (ch == 'p') {
                bld += "F2";
            } else if (ch == 'q') {
                bld += "F3";
            } else if (ch == 'r') {
                bld += "F4";
            } else if (ch == 's') {
                bld += "F5";
            } else if (ch == 't') {
                bld += "F6";
            } else if (ch == 'u') {
                bld += "F7";
            } else if (ch == 'v') {
                bld += "F8";
            } else if (ch == 'w') {
                bld += "G1";
            } else if (ch == 'x') {
                bld += "G2";
            } else if (ch == 'y') {
                bld += "G3";
            } else if (ch == 'z') {
                bld += "G4";
            } else if (ch == '.') {
                bld += "G5";
            } else if (ch == ',') {
                bld += "G6";
            } else if (ch == '1') {
                bld += "G7";
            } else if (ch == '2') {
                bld += "G8";
            } else if (ch == '3') {
                bld += "H1";
            } else if (ch == '4') {
                bld += "H2";
            } else if (ch == '5') {
                bld += "H3";
            } else if (ch == '6') {
                bld += "H4";
            } else if (ch == '7') {
                bld += "H5";
            } else if (ch == '8') {
                bld += "H6";
            } else if (ch == '9') {
                bld += "H7";
            } else if (ch == '0') {
                bld += "H8";
            } else if (ch == ' ') {
                bld += " ";
            }
        }

        return bld;
    }

    String EncryptTwo(String txt) {
        String bld = "";

        for (int x = 0; x <= txt.length() - 1; x++) {
            char ch = txt.charAt(x);
            int ascii = (int) ch;

            if (ch == 'Y') {
                ascii = 65;
            } else if (ch == 'Z') {
                ascii = 66;
            } else if (ch == 'y') {
                ascii = 97;
            } else if (ch == 'z') {
                ascii = 98;
            } else if ((ch >= 'A' && ch <= 'X') ||
                       (ch >= 'a' && ch <= 'x')) {
                ascii += 2;
            }

            bld += (char) ascii;
        }

        return bld;
    }

    String EncryptThree(String txt) {
        String bld = "";

        for (int x = 0; x < txt.length(); x++) {
            char ch = txt.charAt(x);

            if (ch == 'A' || ch == 'a') {
                bld += ".-";
            } else if (ch == 'B' || ch == 'b') {
                bld += "-...";
            } else if (ch == 'C' || ch == 'c') {
                bld += "-.-.";
            } else if (ch == 'D' || ch == 'd') {
                bld += "-..";
            } else if (ch == 'E' || ch == 'e') {
                bld += ".";
            } else if (ch == 'F' || ch == 'f') {
                bld += "..-.";
            } else if (ch == 'G' || ch == 'g') {
                bld += "--.";
            } else if (ch == 'H' || ch == 'h') {
                bld += "....";
            } else if (ch == 'I' || ch == 'i') {
                bld += "..";
            } else if (ch == 'J' || ch == 'j') {
                bld += ".---";
            } else if (ch == 'K' || ch == 'k') {
                bld += "-.-";
            } else if (ch == 'L' || ch == 'l') {
                bld += ".-..";
            } else if (ch == 'M' || ch == 'm') {
                bld += "--";
            } else if (ch == 'N' || ch == 'n') {
                bld += "-.";
            } else if (ch == 'O' || ch == 'o') {
                bld += "---";
            } else if (ch == 'P' || ch == 'p') {
                bld += ".--.";
            } else if (ch == 'Q' || ch == 'q') {
                bld += "--.-";
            } else if (ch == 'R' || ch == 'r') {
                bld += ".-.";
            } else if (ch == 'S' || ch == 's') {
                bld += "...";
            } else if (ch == 'T' || ch == 't') {
                bld += "-";
            } else if (ch == 'U' || ch == 'u') {
                bld += "..-";
            } else if (ch == 'V' || ch == 'v') {
                bld += "...-";
            } else if (ch == 'W' || ch == 'w') {
                bld += ".--";
            } else if (ch == 'X' || ch == 'x') {
                bld += "-..-";
            } else if (ch == 'Y' || ch == 'y') {
                bld += "-.--";
            } else if (ch == 'Z' || ch == 'z') {
                bld += "--..";
            } else if (ch == ' ') {
                bld += " / ";
            }
        }

        return bld;
    }

    void init() {
        String test = "Hello World";

        System.out.println(EncryptOne(test));
        String encoded1 = EncryptOne(test);

        System.out.println(EncryptTwo(test));
        String encoded2 = EncryptTwo(encoded1);

        System.out.println(EncryptThree(test));
        String encoded3 = EncryptThree(encoded2);
    }
}
