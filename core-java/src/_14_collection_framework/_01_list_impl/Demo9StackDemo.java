package _14_collection_framework._01_list_impl;

import java.util.Stack;

public class Demo9StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("a");
        stack.push("b");
        stack.push("c");
        stack.push("d");
        stack.push("e");

        System.out.println("Top of stack " + stack.peek());
        System.out.println("is stack empty? " + stack.isEmpty());
        System.out.println("search a " + stack.search("a"));

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());//EmptyStackException


    }
}
