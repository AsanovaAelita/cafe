package org.example.innerClass;


public class OutterMain {
    public static void main(String[] args) {

        OutterCl outterObject = new OutterCl();
        OutterCl.InnerClass innerObj = outterObject.new InnerClass();
        System.out.println(outterObject.x * innerObj.y);
    }
}