package com.ygswglxt.common;

import lombok.Data;
import java.io.Serializable;

@Data
public class UserInfo implements Serializable {
    private Long userId;
    private String username;
    private String role;
    private String name;
}

