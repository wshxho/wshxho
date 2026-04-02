package org.example;

import lombok.Data;

@Data
public class order {
    private int id;
    private String name;
    private int price;
    private int num;
    private int total;
    public order() {
        super();
        // TODO Auto-generated constructor stub
        this.total = price * num;
    }
   }
