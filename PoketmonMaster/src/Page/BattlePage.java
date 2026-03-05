package Page;

import java.util.Scanner;

public class BattlePage {
    public void BattlePage(){

            //배틀하기
            System.out.println("옵션을 선택하십시오");
            System.out.println("1. 공격하기");
            System.out.println("2. 회복하기");
            System.out.println("3. 잡기");
            System.out.println("4. 도망가기");
            int no = sc.nextInt();

            switch(no) {
                case 1:
                    break;
                case 2:
                    break;
                case 3 :
                    break;
                case 4 :
                    break ;
                case 9 :
                    System.out.println("프로그램을 종료합니다.");
                    break;
                default:
                    System.out.println("잘못된 번호 입력");
                    break;
            }
            if(no==9){
                System.out.println("프로그램 종료");
                break;

            }else if(battleStatus == 2) {
                System.out.println("프로그램 종료");
                break;
            }
        }

}

