package AttackSkill;

import java.util.ArrayList;
import java.util.List;

public class AttackSkillDex {
    List<AttackSkillDTO> SkillList = new ArrayList<>();



    public AttackSkillDex(){};

    public AttackSkillDex(List<AttackSkillDTO> skillList) {
        SkillList = skillList;
    }

    public List<AttackSkillDTO> getSkillList() {
        return SkillList;
    }

    public void setSkillList(List<AttackSkillDTO> skillList) {
        SkillList = skillList;
    }

    public void addSkill(List<AttackSkillDTO> skillList) {
        SkillList.add(i , );
    }

    @Override
    public String toString() {
        return "AttackSkillDex{" +
                "SkillList=" + SkillList +
                '}';
    }


}
