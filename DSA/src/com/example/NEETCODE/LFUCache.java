package com.example.NEETCODE;

import java.util.HashMap;
import java.util.Map;

class ListNode {
    int key;
    int val;
    int freq;

    ListNode prev;
    ListNode next;

    ListNode(int key, int val) {
        this.key = key;
        this.val = val;
        this.freq = 1;
    }
}

class DoublyLinkedList {
    private ListNode left;
    private ListNode right;
    private int size;

    DoublyLinkedList() {
        left = new ListNode(0, 0);
        right = new ListNode(0, 0);

        left.next = right;
        right.prev = left;

        size = 0;
    }

    public int length() {
        return size;
    }

    public void pushRight(ListNode node) {
        ListNode prev = right.prev;

        prev.next = node;
        node.prev = prev;

        node.next = right;
        right.prev = node;

        size++;
    }

    public void pop(ListNode node) {
        ListNode prev = node.prev;
        ListNode next = node.next;

        prev.next = next;
        next.prev = prev;

        node.prev = null;
        node.next = null;

        size--;
    }

    public ListNode popLeft() {
        ListNode node = left.next;
        pop(node);
        return node;
    }
}

public class LFUCache {

    private int capacity;
    private int lfuCount;

    private Map<Integer, ListNode> nodeMap;
    private Map<Integer, DoublyLinkedList> listMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.lfuCount = 0;

        nodeMap = new HashMap<>();
        listMap = new HashMap<>();
    }

    private void counter(ListNode node) {
        int count = node.freq;

        listMap.get(count).pop(node);

        if (count == lfuCount && listMap.get(count).length() == 0) {
            lfuCount++;
        }

        node.freq++;

        listMap.putIfAbsent(node.freq, new DoublyLinkedList());
        listMap.get(node.freq).pushRight(node);
    }

    public int get(int key) {

        if (!nodeMap.containsKey(key)) {
            return -1;
        }

        ListNode node = nodeMap.get(key);

        counter(node);

        return node.val;
    }

    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        if (nodeMap.containsKey(key)) {

            ListNode node = nodeMap.get(key);

            node.val = value;
            counter(node);

            return;
        }

        if (nodeMap.size() == capacity) {

            ListNode toRemove = listMap.get(lfuCount).popLeft();

            nodeMap.remove(toRemove.key);
        }

        ListNode node = new ListNode(key, value);

        nodeMap.put(key, node);

        listMap.putIfAbsent(1, new DoublyLinkedList());
        listMap.get(1).pushRight(node);

        lfuCount = 1;
    }

     static void main(String[] args) {

        LFUCache cache = new LFUCache(2);


        cache.put(1, 1);
        cache.put(2, 2);

        System.out.println(cache.get(1)); // 1

        cache.put(3, 3);

        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 3

        cache.put(4, 4);

        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 4
    }
}