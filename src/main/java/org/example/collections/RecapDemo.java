package org.example.collections;

import java.util.ArrayList;
import java.util.List;

public class RecapDemo {
        public static int test() {
            try {
                System.out.println("A");
                int x = 10 / 0;
                System.out.println("B");
                return 1;
            } catch (ArithmeticException e) {
                System.out.println("C");
                return 2;
            } finally {
                System.out.println("D");
            }
        }

        public static void main(String[] args) {
            System.out.println(test());
        }
    }
