public class Q4WordsInSentence {


    


    static int WordCount(String a) {

        String[] words = a.split("\\s+");

        return words.length;
    }

    public static void main(String[] args) {
        
        String sentence = "Count the words in a sentence.";

        System.out.println(WordCount(sentence));
    }
}

