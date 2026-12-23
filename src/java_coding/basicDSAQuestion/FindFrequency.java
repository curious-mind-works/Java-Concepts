package java_coding.basicDSAQuestion;

public class FindFrequency {
    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 6, 7, 8, 9, 2, 3, 1, 2, 1, 8, 1, 7, 4};
        int n = arr.length;
        int[] frequency = new int[10];

        for(int i=0;i<n;i++){
            frequency[arr[i]]++;
        }
        System.out.println("Frequency number :" );
        for(int i=0;i<9;i++){
            System.out.println(i + " : " + frequency[i]);
        }
    }
}
