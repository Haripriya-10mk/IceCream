package com.example.IceCream;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IcecreamService {
    private List<Icecream> order=new ArrayList<>();
    private int id=001;
    public Icecream orderIcecream(String name,String flavour){
        Icecream obj=new Icecream();
        obj.setId(id++);
        obj.setName(name);
        obj.setFlavour(flavour);
        order.add(obj);
        return obj;
    }
    public List<Icecream> getOrders(){
        return order;
    }
}
