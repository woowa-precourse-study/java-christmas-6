package christmas.service;

import christmas.domain.Order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventService {
    public void calculateBenefit(List<String> menus, Integer date){
        HashMap<String,Integer> menusAmount=new HashMap<>();
        for (String menu:menus){
            List<String> element= List.of(menu.split("-"));
            menusAmount.put(element.get(0), Integer.parseInt(element.get(1)));
        }
        Order order=new Order(menusAmount,date);




    }

}
