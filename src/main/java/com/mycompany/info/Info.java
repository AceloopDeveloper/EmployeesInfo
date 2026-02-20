package com.mycompany.info;

public class Info {

    public static void main(String[] args) {
        
        Employee user1 = new Employee("Ace","COC","CDO","PROJECT","IT",20);
        user1.setfname("NANA");
        user1.setlname("BABA");
        String userfname = user1.getlname();
        String userlname = user1.getfname();
        System.out.println(userfname);
        System.out.println(userlname);
        
    }
}
