package Java2;
//reverse sentence without reversing words in a sentence.
public class ReverseSentenceNoteWords {
	public static void main(String[] args) {
		String input = "Aashish Yadav Monika Yadav";
		String[] input1 = input.split(" ");
		String output = "";
		for (int i = input1.length - 1; i >= 0; i--) {
			output = output + input1[i] + " ";
		}
		System.out.println(output);
	}
}
