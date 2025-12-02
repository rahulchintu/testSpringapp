package org.rahul;

import org.rahul.Controller.Student;
import org.rahul.Entity.Employee;
import org.rahul.db.Straams;
import org.rahul.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@SpringBootApplication

public class StudentApplication {
    public static void main(String[] args) {
//        ApplicationContext context=  SpringApplication.run(StudentApplication.class, args);
//
//        String input = "SpringBoot";
//        Map<Character,Long> count = input.chars()
//                .mapToObj(c ->(char) c)
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//        System.out.println(count);
//
//        Map<String, Integer> map = new HashMap<>();
//        map.put("Apple", 5);
//        map.put("Banana", 2);
//        map.put("Cherry", 7);
//        map.put("Mango", 3);
//
//        Map<String,Integer> map2 = map.entrySet()
//                .stream()
//                .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
//                .collect(
//                        Collectors.toMap(
//                                Map.Entry::getKey,
//                                Map.Entry::getValue,
//                                (e1,e2) -> e1,
//                                LinkedHashMap::new
//                        )
//                );
//        System.out.println(map2);
//        List<StringBuffer> li = new ArrayList<>();
//        li.add(new StringBuffer("Apple  "));
//        li.add(new StringBuffer("   Ban  ana   "));
//        li.add(new StringBuffer("Cherry"));
//        li.add(new StringBuffer("Mango"));
//
//        li.forEach(str  -> System.out.println(str.toString().replaceAll(" ","")));
//        String str = "mom";
//        StringBuffer sb = new StringBuffer(str);


        Straams s = new Straams();
        s.runStreams();



    }
}
