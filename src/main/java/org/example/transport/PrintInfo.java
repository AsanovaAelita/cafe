package org.example.transport;

public class PrintInfo {
    public static void main(String[] args) {


        Transport transport = new Transport();

        Transport boat = new Boat();
        boat.move();

        Transport car = new Car();
        car.move();

        Transport plane = new Plane();
        plane.move();
    }

}
