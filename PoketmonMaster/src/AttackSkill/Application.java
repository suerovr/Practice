package AttackSkill;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        //스킬 추가
        AttackSkillDTO skill0 = new AttackSkillDTO("화염방사", 40, "푸아아아악" );
        AttackSkillDTO skill1 = new AttackSkillDTO("물대포", 30, "푸다다다다닥" );
        AttackSkillDTO skill2 = new AttackSkillDTO("잎날가르기", 30, "호롤로로록" );
        AttackSkillDTO skill3 = new AttackSkillDTO("섀도우볼", 50, "우가가가가각" );


        List<AttackSkillDTO> skillList = new ArrayList<>();

        

;        //스킬 list에 추가
        AttackSkillDex skillDex = new AttackSkillDex();
            skillDex.addSkill(skillList);



    }
}
