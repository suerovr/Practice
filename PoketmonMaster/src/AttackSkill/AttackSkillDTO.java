package AttackSkill;

public class AttackSkillDTO {
    private String skillName;
    private int skillDamage;
    private String skillEffect;

    public AttackSkillDTO(){};
    public AttackSkillDTO(String skillName, int skillDamage, String skillEffect) {
        this.skillName = skillName;
        this.skillDamage = skillDamage;
        this.skillEffect = skillEffect;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public int getSkillDamage() {
        return skillDamage;
    }

    public void setSkillDamage(int skillDamage) {
        this.skillDamage = skillDamage;
    }

    public String getSkillEffect() {
        return skillEffect;
    }

    public void setSkillEffect(String skillEffect) {
        this.skillEffect = skillEffect;
    }



}
