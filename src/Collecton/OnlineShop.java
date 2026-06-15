package Collecton;

import java.util.ArrayList;

public class OnlineShop {
        String name;
        int price;
        OnlineShop(String name,int price)
        {
            this.name=name;
            this.price=price;
        }
    public static void main(String[] args) {
            OnlineShop o=new OnlineShop("laptop",45000);
            OnlineShop o1=new OnlineShop("mobile",25000);
            OnlineShop o2=new OnlineShop("headphone",900);
            OnlineShop o3=new OnlineShop("smartwatch",2500);
            ArrayList<OnlineShop> a=new ArrayList<>();
            a.add(o);
            a.add(o1);
            a.add(o2);
            a.add(o3);
        System.out.println("Products=");
            for(OnlineShop i:a)
            {
                System.out.println("Name="+i.name+"Price="+i.price);
            }
        System.out.println("After Updte=");
        for(OnlineShop i:a)
        {
            if(i.price==2500)
            {
                i.name="PC";
                break;
            }
        }
        for(OnlineShop i:a)
        {
            System.out.println("Name="+i.name+" Price="+i.price);
        }
        System.out.println("After Remove=");
        a.remove(o);
        for(OnlineShop i:a)
        {
            System.out.println("Name="+i.name+"Price="+i.price);
        }













    }

    }
