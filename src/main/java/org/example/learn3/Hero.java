package org.example.learn3;

import lombok.*;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Hero {
    String name;
    float hp;
    float armor;
    int movespeed;
    public static void main(String[] args) {
        Hero hero = Hero.builder().build();
    }
}
