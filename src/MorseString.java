//make a morse string class to use for the morse code tree
public class MorseString implements Comparable<MorseString> {
    //instance variables
    private String letter;
    private String morse;
    //constructor
    public MorseString(String letter, String morse){
        this.letter = letter;
        this.morse = morse;
    }
    //get and set
    public String getLetter() {
        return letter;
    }

    public void setLetter(String letter) {
        this.letter = letter;
    }

    public String getMorse() {
        return morse;
    }

    public void setMorse(String morse) {
        this.morse = morse;
    }
    @Override
    //override the compare to method return -1 if the morse code has a - before the other and 1 if it has a . before other
    //return 0 if the morse codes are the same
    public int compareTo(MorseString other) {
        int value = 0;
        if (this.morse.equals(other.morse)) {
            return 0;
        }
        //find the minimum length between two
        int minLen = Math.min(this.morse.length(),other.morse.length());
        for(int i = 0;  i < minLen; i++) {//loop through codes
            char objChar = this.morse.charAt(i);
            char otherChar = other.morse.charAt(i);
            //when the characters are different they're changed
            if(objChar != otherChar){
                if(otherChar == '-') {//other has a dash before this so it's bigger
                    return 1;
                } else {//other has a . so it's smaller
                    return -1;
                }
            }
        }
        //since it never differed one must be a parent or ancestor of the other meaning one's length is bigger than the other
        if(this.morse.length()>other.morse.length()){
            if(this.morse.startsWith(other.morse)){//check if it starts with other
                char objChar = this.morse.charAt(other.morse.length());
                if(objChar == '-')
                    value = 1;
                else
                    value = -1;
            }
        }
        else{
            if(other.morse.startsWith(this.morse)){//check if other starts with this
                char otherChar = other.morse.charAt(this.morse.length());
                if(otherChar == '-')
                    value = -1;
                else
                    value = 1;
            }
        }
        return value;
    }
    @Override
    //override the toString method
    public String toString(){
        String s = "";
        s += letter + ", " + morse;
        return s;
    }
}