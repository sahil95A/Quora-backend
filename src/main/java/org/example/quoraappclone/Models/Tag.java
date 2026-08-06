package org.example.quoraappclone.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Tag extends BaseModel {

    private String name;

    @ManyToMany(mappedBy = "followedTags")
    private Set<User> followers;

}
