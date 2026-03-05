package poketmon;

import java.util.Arrays;

public class PokemonDTO {

    // DTO 로 필드 옮기기
    private int lv;
    private int hp;
    private String[] Skill;
    private String bark;
    private String name;

    public PokemonDTO() {
    }

    public PokemonDTO(int lv, int hp, String[] skill, String bark, String name) {
        this.lv = lv;
        this.hp = hp;
        Skill = skill;
        this.bark = bark;
        this.name = name;
    }

    public int getLv() {
        return lv;
    }

    public void setLv(int lv) {
        this.lv = lv;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String[] getSkill() {
        return Skill;
    }

    public void setSkill(String[] skill) {
        Skill = skill;
    }

    public String getBark() {
        return bark;
    }

    public void setBark(String bark) {
        this.bark = bark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "PokemonDTO{" +
                "lv=" + lv +
                ", hp=" + hp +
                ", Skill=" + Arrays.toString(Skill) +
                ", bark='" + bark + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
