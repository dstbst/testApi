package com.mycompany.booking.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MythologyCharacter {
    private Integer id;
    private String name;
    private String category;  // gods, heroes, creatures
    private String desc;      // описание (в БД поле description)
    private String img;       // URL картинки
}