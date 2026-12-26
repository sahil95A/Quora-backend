package org.example.quoraappclone.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Set;

@Entity
@Data
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class Tag extends BaseModel {

    private String name;

    @ManyToMany(mappedBy = "followedTags")
    private Set<User> followers;

}
