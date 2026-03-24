package week3;

public class qno2 {

	public static void main(String[] args) {
		 float[] numbers = {10.5f, 20.5f, 30.0f, 40.5f};
	        float sum = 0;
	        for (float num : numbers) {
	            sum += num;
	        }
	        float average = sum / numbers.length;
	        System.out.println("Sum = " + sum);
	        System.out.println("Average = " + average);


	}

}
