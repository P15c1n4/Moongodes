package com.moongodes.site.entity.runUpload;


import com.moongodes.site.entity.UserEntity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "characters")
public class CharEntity {

    @Id
    @Column(name = "character_id")
    private UUID characterId;

    @Column(name = "name")
    private String name;

    @Column(name = "class")
    private int characterClass;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity userId;


    public CharEntity(){
        this.characterId = UUID.randomUUID();
    }

    public CharEntity(UserEntity userId, String name, int characterClass) {
        this.characterId = UUID.randomUUID();
        this.userId = userId;
        this.name = name;
        this.characterClass = characterClass;
    }

    public UUID getCharacterId() {
        return characterId;
    }

    public void setCharacterId(UUID characterId) {
        this.characterId = characterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCharacterClass() {
        return characterClass;
    }

    public void setCharacterClass(int characterClass) {
        this.characterClass = characterClass;
    }

    public UserEntity getUserId() {
        return userId;
    }

    public void setUserId(UserEntity userId) {
        this.userId = userId;
    }
}
