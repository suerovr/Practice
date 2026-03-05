import java.util.Scanner;
import java.util.concurrent.locks.Condition;

public class LoopPractice {
    Scanner sc = new Scanner(System.in);

    public void practice11(){
        System.out.print("시작 숫자: ");
        int startNumber = sc.nextInt();
        System.out.print("공차: ");
        int D = sc.nextInt();

        int[] value = new int[10];

        for (int i = 0; i <value.length; i++){
            value[i] = startNumber;
            startNumber += D;
            System.out.println(value[i]+ " ");
        }
    }

    public void practice5(){
        LoopPractice app = new LoopPractice();

        System.out.print("정수1: ");
        int num1 = sc.nextInt();
        System.out.print("정수2: ");
        int num2 = sc.nextInt();
        System.out.print("비교값: ");
        int comparsionValue = sc.nextInt();
        System.out.println(app.compare(num1, num2, comparsionValue));

    public boolean compare(int a, int b, int c){

        if(c<=a || c>b){
            return true;
        }else{
            return false;
        }
    }
}

