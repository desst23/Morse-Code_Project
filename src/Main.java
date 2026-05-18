import java.util.Scanner;
public class Main {
    //decodes the inputted morse to english
    public static String decode(BinarySearchTree<MorseString> tree, String morseCode){
        String eng = "";
        if(morseCode.contains("#")) {//make sure the end signal character is in the morse code
            String[] words = new String[morseCode.length()];
            words = morseCode.split("  ");//split into words
            for (int i = 0; i < words.length; i++) {
                String[] lets = new String[words.length];//split words into letters
                lets = words[i].split(" ");
                for(int j = 0; j<lets.length;j++) {
                    if (lets[j].contains("#")){//if the letter morse code has the end signal
                        String let = lets[j].substring(0,lets[j].length()-1);//remove the #
                        //get the morse string with the corresponding letter
                        MorseString morse = tree.get(new MorseString("", let));
                        if(morse!=null) {
                            eng += morse.getLetter();//add the correct letter to the english string
                        }
                        //-.. . ... - .. -. -.--  - .-. --- - -- .- -.#

                        else{
                            //the code inputted isn't a valid morse code so stop and display error message
                            eng= "Invalid morse code inputted make sure you have inputted the correct morse code.";
                            break;
                        }
                        break;
                    } else if (lets[j].length() > 4) {//each morse has 4 or less so there's a spacing error
                        eng = "The string doesn't have correct spacing. " +
                                "\nMake sure to put (_) between each letter and (__) between each word. " +
                                "\n'_' means a space";
                        break;
                    } else {
                        //get the morse string with the corresponding letter
                        MorseString morse = tree.get(new MorseString("", lets[j]));
                        if(morse!= null) {
                            eng += morse.getLetter();//add the correct letter to the english string
                        }
                        else{
                            //the code inputted isn't a valid code so stop and display error message
                            eng= "Invalid morse code inputted make sure you have inputted the correct morse code.";
                            break;
                        }
                    }
                }
                eng += " ";//adds space between words
            }
        }
        else{
            eng = "The string doesn't have an end symbol (#) please insert a correct one";//error message
        }
        return eng;
    }
    public static void main(String[] args) {
        //create a tree to hold the right order of the Morse String '.' means go left '-' mean go right
        BinarySearchTree<MorseString> translate = new BinarySearchTree<MorseString>();
        //add the Morse Strings in the order of the tree to make sure it's in the correct order
        translate.add(new MorseString(" ",""));
        translate.add(new MorseString("E","."));
        translate.add(new MorseString("T","-"));
        translate.add(new MorseString("I",".."));
        translate.add(new MorseString("A",".-"));
        translate.add(new MorseString("N","-."));
        translate.add(new MorseString("M","--"));
        translate.add(new MorseString("S","..."));
        translate.add(new MorseString("U","..-"));
        translate.add(new MorseString("R",".-."));
        translate.add(new MorseString("W",".--"));
        translate.add(new MorseString("D","-.."));
        translate.add(new MorseString("K","-.-"));
        translate.add(new MorseString("G","--."));
        translate.add(new MorseString("O","---"));
        translate.add(new MorseString("H","...."));
        translate.add(new MorseString("V","...-"));
        translate.add(new MorseString("F","..-."));
        translate.add(new MorseString("L",".-.."));
        translate.add(new MorseString("P",".--."));
        translate.add(new MorseString("J",".---"));
        translate.add(new MorseString("B","-..."));
        translate.add(new MorseString("X","-..-"));
        translate.add(new MorseString("C","-.-."));
        translate.add(new MorseString("Y","-.--"));
        translate.add(new MorseString("Z","--.."));
        translate.add(new MorseString("Q","--.-"));
        //displayed to user
        System.out.println("Hello! Please input a morse code with a space in between each letter" +
                "\n and a double space between each word. At the end include a # to symbolize the end.");
        Scanner input = new Scanner(System.in);
        System.out.println(decode(translate,input.nextLine()));//get the user input, decode and display it
        System.exit(0);//exit the program
    }
}
