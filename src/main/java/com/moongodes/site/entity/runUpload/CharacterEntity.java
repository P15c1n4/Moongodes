package com.moongodes.site.entity.runUpload;

import com.moongodes.site.entity.UserEntity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "characters")
public class CharacterEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "damage_total")
    private long damageTotal;

    @Column(name = "damage_ps")
    private int damagePS;

    @Column(name = "damage_percent")
    private int damagePercent;

    @Column(name = "critical_percent")
    private int criticalPercent;

    @Column(name = "class")
    private int characterClass;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity userId;

    @OneToOne
    @JoinColumn(name = "buffs_id")
    private BuffsEntity buffs;

    public CharacterEntity() {
        this.id = UUID.randomUUID();
    }

    public CharacterEntity(String name, long damageTotal, int damagePS, int damagePercent, int criticalPercent, int characterClass, UserEntity userId, BuffsEntity buffs) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.damageTotal = damageTotal;
        this.damagePS = damagePS;
        this.damagePercent = damagePercent;
        this.criticalPercent = criticalPercent;
        this.characterClass = characterClass;
        this.userId = userId;
        this.buffs = buffs;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getDamageTotal() {
        return damageTotal;
    }

    public void setDamageTotal(long damageTotal) {
        this.damageTotal = damageTotal;
    }

    public int getDamagePS() {
        return damagePS;
    }

    public void setDamagePS(int damagePS) {
        this.damagePS = damagePS;
    }

    public int getDamagePercent() {
        return damagePercent;
    }

    public void setDamagePercent(int damagePercent) {
        this.damagePercent = damagePercent;
    }

    public int getCriticalPercent() {
        return criticalPercent;
    }

    public void setCriticalPercent(int criticalPercent) {
        this.criticalPercent = criticalPercent;
    }

    public int getCharacterClass() {
        return characterClass;
    }

    public void setCharacterClass(int characterClass) {
        this.characterClass = characterClass;
    }

    public BuffsEntity getBuffs() {
        return buffs;
    }

    public void setBuffs(BuffsEntity buffs) {
        this.buffs = buffs;
    }

    public UserEntity getUserId() {
        return userId;
    }

    public void setUserId(UserEntity userId) {
        this.userId = userId;
    }
}
