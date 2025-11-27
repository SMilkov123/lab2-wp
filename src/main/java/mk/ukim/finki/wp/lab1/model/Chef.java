package mk.ukim.finki.wp.lab1.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.*;

@Data
@AllArgsConstructor
public class Chef {

    Long id;
    String firstName;
    String lastName;
    String bio;
    List<Dish> dishes;

}