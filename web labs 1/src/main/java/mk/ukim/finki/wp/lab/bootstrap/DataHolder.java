package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();


    @PostConstruct
    public void initializeData(){
        dishes.add(new Dish("Beef", "Tender beef wrapped in pastry with mushroom duxelles", "Main Course", 5));
        dishes.add(new Dish("Margherita Pizza", "Classic Italian pizza with tomatoes, mozzarella, and basil", "Main Course", 4));
        dishes.add(new Dish("Chocolate Lava Cake", "Warm chocolate cake with molten center", "Dessert", 5));
        dishes.add(new Dish("Caesar Salad", "Crisp romaine lettuce with Caesar dressing and croutons", "Appetizer", 3));
        dishes.add(new Dish("Tom Yum Soup", "Spicy and sour Thai soup with shrimp", "Soup", 4));

        chefs.add(new Chef(
                0L,
                "Gordon",
                "Ramsay",
                "World-renowned British chef known for his fiery personality.",
//                    List.of(dishes.get(0))
                new ArrayList<>(List.of())

        ));
        chefs.add(new Chef(
                1L,
                "Deko",
                "Filipcev",
                "Doktor making doner with his hearth",
                new ArrayList<>(List.of())
        ));
        chefs.add(new Chef(
                2L,
                "Massimo",
                "Bottura",
                "Innovative Italian chef celebrated for modern interpretations of classic Italian dishes.",
                new ArrayList<>(List.of())
        ));

        chefs.add(new Chef(
                3L,
                "Heston",
                "Blumenthal",
                "Pioneer of molecular gastronomy, known for creative and scientific cooking methods.",
                new ArrayList<>(List.of())
        ));

        chefs.add(new Chef(
                4L,
                "Dominique",
                "Crenn",
                "French chef and artist whose poetic approach to cuisine earned her three Michelin stars.",
                new ArrayList<>(List.of())
        ));
    }
}