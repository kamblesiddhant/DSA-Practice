package basicQuestions;

import java.util.ArrayList;
import java.util.List;

public class FindLargestNumber {

    public static void main(String[] args) {

        List<Integer> num = new ArrayList<>();

        num.add(10);
        num.add(50);
        num.add(20);
        num.add(30);

        System.out.println(num);
        int largest = 0;

        for (int i = 1; i<num.size(); i++){
            if (largest < num.get(i)){
                largest = num.get(i);
            }
        }
        System.out.print(largest);
    }
}
