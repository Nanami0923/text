package com.example.entity;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@Scope("prototype")
public class Student {
    /* 1. 常量注入 */
    private String name;
    private int age;

    /* 2. Bean 注入 */
//    @Autowired
//    @Qualifier("address")
    @Resource(name = "address")
    private Address address;

    /* 3. 数组注入 */
    private String[] books;

    /* 4. List 注入 */
    private List<String> hobbies;

    /* 5. Set 注入 */
    private Set<String> games;

    /* 6. Map 注入 */
    private Map<String, String> cards;

    /* 7. NULL 注入 */
    private Object wife;

    /* 8. Properties 注入 */
    private Properties info;

    /* ====== Setter 方法 ====== */
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setAddress(Address address) { this.address = address; }
    public void setBooks(String[] books) { this.books = books; }
    public void setHobbies(List<String> hobbies) { this.hobbies = hobbies; }
    public void setGames(Set<String> games) { this.games = games; }
    public void setCards(Map<String, String> cards) { this.cards = cards; }
    public void setWife(Object wife) { this.wife = wife; }
    public void setInfo(Properties info) { this.info = info; }

    public void show() {
        System.out.println("常量(name/age) = " + name + "/" + age);
        System.out.println("Bean(address)  = " + address);
        System.out.println("数组(books)    = " + Arrays.toString(books));
        System.out.println("List(hobbies)  = " + hobbies);
        System.out.println("Set(games)     = " + games);
        System.out.println("Map(cards)     = " + cards);
        System.out.println("NULL(wife)     = " + wife);
        System.out.println("Properties(info)=" + info);
    }
}