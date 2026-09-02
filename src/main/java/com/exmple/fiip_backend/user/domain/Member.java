package com.exmple.fiip_backend.user.domain;

import lombok.Getter;

@Getter
public class Member {

    private Long id; // 시스템 id
    private  String name; // 이름


    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
