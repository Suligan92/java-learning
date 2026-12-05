package org.example.generics;

public class RecapGenerics {
    public static void main(String[] args) {
//        Box<String> box = new Box<>("salut");
//        String s = box.get();
//        Integer n = box.get();

        ObjectBox ob = new ObjectBox("salut");
        Integer m = (Integer) ob.get();
        System.out.println("Gata");

    }
}
