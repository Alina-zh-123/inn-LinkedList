package com.zhilyuk.user.entity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.NoSuchElementException;

public class MyLinkedList<T> {
    private static final Logger logger = LogManager.getLogger(MyLinkedList.class);

    public static class Node<T> {
        private Node<T> next;
        private Node<T> prev;
        private T data;

        public Node(Node<T> prev, Node<T> next, T data) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    int getSize() {
        return size;
    }

    public void addFirst(T data) {
        Node<T> node = new Node<>(null, head, data);
        if (isEmpty()) {
            tail = node;
        } else {
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void addLast(T data) {
        Node<T> node = new Node<>(tail, null, data);
        if (isEmpty()) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public void add(int index, T data) {
        if (index < 0 || index > size - 1) {
            logger.error("Invalid index:{}, index must be between 0 and {}", index, size - 1);
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (index == 0) {
            addFirst(data);
            return;
        } else if (index == size - 1) {
            addLast(data);
            return;
        }
        Node<T> nodeIndex = get(index);
        Node<T> node = new Node<>(nodeIndex.prev, nodeIndex, data);
        nodeIndex.prev.next = node;
        nodeIndex.prev = node;

        size++;
    }

    public Node<T> getFirst() {
        if (isEmpty()) {
            logger.error("No elements in the list, can't get first");
            throw new NoSuchElementException("List is empty");
        }
        return head;
    }

    public Node<T> getLast() {
        if (isEmpty()) {
            logger.error("No elements in the list, cant get last");
            throw new NoSuchElementException("List is empty");
        }
        return tail;
    }

    public Node<T> get(int index) {
        if (index < 0 || index > size - 1) {
            logger.error("Invalid index:{}, index must be between 0 and {}", index, size - 1);
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node<T> res;
        if (index < size / 2) {
            res = head;
            for (int i = 0; i < index; i++) {
                res = res.next;
            }
        } else {
            res = tail;
            for (int i = size - 1; i > index; i--) {
                res = res.prev;
            }
        }
        return res;
    }

    public Node<T> removeFirst() {
        if (isEmpty()) {
            logger.error("No elements in the list, cant remove first");
            throw new NoSuchElementException("List is empty");
        }
        Node<T> res = head;

        if  (size == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        size--;
        return res;
    }

    public Node<T> removeLast() {
        if (isEmpty()) {
            logger.error("No elements in the list, cant remove last");
            throw new NoSuchElementException("List is empty");
        }
        Node<T> res = tail;

        if  (size == 1) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;
        return res;
    }

    public Node<T> remove(int index) {
        if (index < 0 || index > size - 1) {
            logger.error("Invalid index:{}, index must be between 0 and {}", index, size - 1);
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node<T> res = get(index);

        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            res.prev.next = res.next;
            res.next.prev = res.prev;
            size--;
        }

        return res;
    }
}
