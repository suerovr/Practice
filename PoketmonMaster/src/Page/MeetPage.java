package Page;

import java.util.Scanner;

public class MeetPage {

    public static void MeetPage(){
        Scanner sc = new Scanner(System.in);
        System.out.println("0로 이동해주세요");
        int i = 0;

        while(i<10){
            System.out.println("0로 이동해주세요" + i + "/10" );
            int input = sc.nextInt();
            if (input == 0){
                i++;
            }else{
                System.out.println("0으로 이동해주세요");
            }
            break;
        }

    }

    //배틀상태
}
