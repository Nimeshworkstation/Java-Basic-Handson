import java.util.Scanner;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class Chapter17 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        List<Integer> numbers = new ArrayList<Integer>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(5);
        numbers.add(16);
        numbers.add(14);
        numbers.add(11);
        numbers.add(10);
        List<String> fruits = new LinkedList<String>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grapes");
        fruits.add("Pineapple");
        fruits.add("Strawberry");
        fruits.add("Watermelon");
        fruits.add("Kiwi");
        fruits.add("Peach");
        Set<String> cars = new TreeSet<String>();
        cars.add("bmw");
        cars.add("Toyota");
        cars.add("Honda");
        cars.add("BMW");
        cars.add("Mercedes");
        cars.add("Audi");
        cars.add("Ford");
        cars.add("Tesla");
        cars.add("audi");
        Set<String> countries = new HashSet<String>();
        countries.add("USA");
        countries.add("Canada");
        countries.add("Germany");
        countries.add("France");
        countries.add("Japan");
        countries.add("India");
        countries.add("Australia");
        countries.add("Brazil");
        countries.add("China");
        countries.add("UK");
        Set<String> rivers = new LinkedHashSet<String>();
        rivers.add("Nile");
        rivers.add("Amazon");
        rivers.add("Yangtze");
        rivers.add("Mississippi");
        rivers.add("Ganges");
        rivers.add("Danube");
        rivers.add("Volga");
        rivers.add("Mekong");
        rivers.add("Thames");
        rivers.add("Rhine");

        // System.out.println(rivers.size() + " " + fruits.size() + " " +
        // countries.size());
        // System.out.println(fruits.get(7));
        // System.out.println(fruits.set(5, "hello"));
        // System.out.println(fruits);
        // Collections.sort(fruits);
        // System.out.println(fruits);

        // System.out.println(rivers);
        // System.err.println(countries);
        // System.out.println(cars);
        // System.out.println(cars.contains("bmw"));
        // System.out.println(countries.contains("bmw"));
        // System.out.println(rivers.contains("bmw"));
        // cars.remove("bmw");
        // cars.remove("toyota");
        // System.out.println(cars);
        // System.out.println(cars);
        Map<String, String> students = new TreeMap<String, String>();

        students.put("nimesh", "Ghimire");
        students.put("sita", "Koirala");
        students.put("ram", "Shrestha");
        students.put("anita", "Poudel");
        students.put("bikash", "Acharya");
        students.put("gita", "Bhandari");
        students.put("hari", "Thapa");
        students.put("sanjay", "Dhakal");
        students.put("kiran", "Basnet");
        students.put("prabin", "Gurung");

        Map<String, Integer> childAges = new HashMap<String, Integer>();

        childAges.put("nimesh", 0);
        childAges.put("ram", 5);
        childAges.put("sita", 3);
        childAges.put("hari", 7);
        childAges.put("gita", 2);
        childAges.put("anita", 6);
        childAges.put("bikash", 4);
        childAges.put("kiran", 1);
        childAges.put("sanjay", 8);
        childAges.put("prabin", 9);

        Map<String, String> germanWords = new LinkedHashMap<String, String>();

        germanWords.put("essen", "to eat");
        germanWords.put("trinken", "to drink");
        germanWords.put("schlafen", "to sleep");
        germanWords.put("lesen", "to read");
        germanWords.put("schreiben", "to write");
        germanWords.put("laufen", "to run");
        germanWords.put("sprechen", "to speak");
        germanWords.put("arbeiten", "to work");
        germanWords.put("lernen", "to learn");
        germanWords.put("spielen", "to play");

        for (String key : germanWords.keySet()) {
            System.out.println(key + " " + germanWords.get(key));

        }
    }

}