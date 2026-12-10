//A prominent northeastern university receives 20,000 student applications.
//Assume that the SAT scores of these individuals is normally distributed with mean 1200
//and standard deviation 100. Suppose the university decides to admit the 5,000 students
//with the best SAT scores. Write a Java program named SAT.java
//to estimate the lowest score that will still be admitted.


import java.util.Arrays;
import java.util.Random;

/*
* I could reverse or use the standard deviation method
* using the SD 100 value and the average SAT score 1200 to find values
* that equal to a 100 SD and have an average of 1200 then organize the values
* to find the lowest value of the 20,000 at index 5000
* */
public class SAT {
    public static void main(String[] args) {
        double[] student= new double[20000];
        Random rand = new Random();
        for(int i = 0; i < 20000; i++){
            student[i] = rand.nextGaussian(1200,100);
        }
        Arrays.sort(student);
        for (double v : student) {
            System.out.print(v);
        }

    }

}
