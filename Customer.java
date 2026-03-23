/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sheha
 */
public class Customer implements Observer{
       private String name;

    public Customer(String name) {
        this.name = name;
    }

       @Override
    public void update(String message) {
        System.out.println(name + " received notification: " + message);
    }
    
}
