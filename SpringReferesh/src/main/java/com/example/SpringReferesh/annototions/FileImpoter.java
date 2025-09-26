package com.example.SpringReferesh.annototions;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class FileImpoter {

    public static void main(String[] args) {
        var configuration = new AnnotationConfigApplicationContext(ImpoterConfiguration.class);
        BaseImpoter baseImpoter = configuration.getBean(BaseImpoter.class);
        printAll(baseImpoter);

        FieldWire fieldWire = configuration.getBean(FieldWire.class);
        fieldWire.printAll();

        MethodWire methodWire = configuration.getBean(MethodWire.class);
        methodWire.printAll();

        ConstructWire constructWire = configuration.getBean(ConstructWire.class);
        constructWire.printAll();
/*        BaseImpoter baseImpoter1 = configuration.getBean("csv",BaseImpoter.class);
        printAll(baseImpoter1);
        Employee employee = configuration.getBean(Employee.class);
        System.out.println(employee.toString());*/

        List<String> list1 = Arrays.asList("a", "b", "c");
        List<String> list2 = Arrays.asList("1", "2", "3");
        List<List<String>> lists = List.of(list1, list2);

        List<List<Object>> result = list1.stream()
                .flatMap(s -> list2.stream()
                        .map(i -> List.of(s, (Object) i)))
                .toList();


        System.out.println(result);

        List<String> names = Arrays.asList("Alice", "Bob");

        String nameLengths = String.valueOf(names.stream()
                .reduce((s, s2) -> s+", " +s2));

        System.out.println(nameLengths);

        Map<Integer, String> map = Stream.of("a","bb","ccc","bb")
                .collect(Collectors.toMap(
                        String::length,
                        s -> s,
                        (s1, s2) -> s1 + "," + s2 // merge function
                ));

        System.out.println(map);
// {1=a, 2=bb, 3=ccc}


    }

    public static void printAll(final BaseImpoter baseImpoter) {
        baseImpoter.importAll();
    }
}
