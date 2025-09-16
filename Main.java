import java.util.Iterator;
import java.util.NoSuchElementException;

// Node 클래스
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// MyLinkedList 클래스
class MyLinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private int size;

    public MyLinkedList() {
        head = null;
        size = 0;
    }

    // add: 맨 끝에 데이터 추가
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // get: index 위치 데이터 가져오기
    public T get(int index) {
        checkIndex(index);
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    // delete: index 위치 데이터 삭제
    public void delete(int index) {
        checkIndex(index);
        if (index == 0) {
            head = head.next;
        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = current.next.next;
        }
        size--;
    }

    public int size() {
        return size;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }

    // Iterator 구현 (for-each 사용 가능)
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}

// Queue (FIFO: 먼저 들어온 게 먼저 나감)
class MyQueue<T> {
    private MyLinkedList<T> list = new MyLinkedList<>();

    public void enqueue(T data) {
        list.add(data);
    }

    public T dequeue() {
        if (list.size() == 0) throw new NoSuchElementException();
        T data = list.get(0);
        list.delete(0);
        return data;
    }

    public int size() {
        return list.size();
    }
}

// Stack (LIFO: 마지막에 들어온 게 먼저 나감)
class MyStack<T> {
    private MyLinkedList<T> list = new MyLinkedList<>();

    public void push(T data) {
        list.add(data);
    }

    public T pop() {
        if (list.size() == 0) throw new NoSuchElementException();
        T data = list.get(list.size() - 1);
        list.delete(list.size() - 1);
        return data;
    }

    public int size() {
        return list.size();
    }
}

// 실행 테스트
public class Main {
    public static void main(String[] args) {
        // MyLinkedList 테스트
        MyLinkedList<String> list = new MyLinkedList<>();
        list.add("안녕");
        list.add("나는");
        list.add("소율이");

        System.out.println("LinkedList 출력:");
        for (String s : list) {
            System.out.println(s);
        }

        list.delete(1); // "나는" 삭제
        System.out.println("삭제 후: " + list.get(1));

        // Queue 테스트
        MyQueue<Integer> queue = new MyQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Queue Dequeue: " + queue.dequeue()); // 10

        // Stack 테스트
        MyStack<Integer> stack = new MyStack<>();
        stack.push(100);
        stack.push(200);
        stack.push(300);
        System.out.println("Stack Pop: " + stack.pop()); // 300
    }
}
