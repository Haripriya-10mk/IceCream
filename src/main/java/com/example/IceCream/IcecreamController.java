package com.example.IceCream;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/icecream")
public class IcecreamController {
    private final IcecreamService service;
    public IcecreamController(IcecreamService service){
        this.service=service;
    }
    @PostMapping("/{name}/{flavour}")
    public Icecream ordersIC(@PathVariable String name,@PathVariable String flavour){
        return service.orderIcecream(name,flavour);
    }
    @GetMapping
    public List<Icecream> getIC(){
        return service.getOrders();
    }
}
