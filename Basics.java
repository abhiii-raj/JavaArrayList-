import java.util.ArrayList;
import java.util.*;
public class Basics{
    public static void main(String args[]){
        ArrayList <Integer> list = new ArrayList<>();
        //add function
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        
        //using .size() function and .get(index)function
        for(int i = 0; i<list.size(); i++){
            System.out.print(list.get(i) + " ");
        }

        System.out.println(list.contains(4));
        list.remove(4); //index mangta hai
        System.out.println(list);
    }
}