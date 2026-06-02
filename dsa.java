import java.util.*;

public class DSAProgram {

// ---------------- LINEAR SEARCH ----------------
static int linearSearch(int arr[], int key){
    for(int i=0;i<arr.length;i++){
        if(arr[i]==key)
            return i;
    }
    return -1;
}

// ---------------- BINARY SEARCH ----------------
static int binarySearch(int arr[], int key){

    int low=0;
    int high=arr.length-1;

    while(low<=high){

        int mid=(low+high)/2;

        if(arr[mid]==key)
            return mid;

        if(arr[mid]<key)
            low=mid+1;
        else
            high=mid-1;
    }

    return -1;
}

// ---------------- BUBBLE SORT ----------------
static void bubbleSort(int arr[]){

    for(int i=0;i<arr.length-1;i++){

        for(int j=0;j<arr.length-i-1;j++){

            if(arr[j]>arr[j+1]){

                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
}

// ---------------- INSERTION SORT ----------------
static void insertionSort(int arr[]){

    for(int i=1;i<arr.length;i++){

        int key=arr[i];
        int j=i-1;

        while(j>=0 && arr[j]>key){
            arr[j+1]=arr[j];
            j--;
        }

        arr[j+1]=key;
    }
}

// ---------------- SELECTION SORT ----------------
static void selectionSort(int arr[]){

    for(int i=0;i<arr.length-1;i++){

        int min=i;

        for(int j=i+1;j<arr.length;j++){
            if(arr[j]<arr[min])
                min=j;
        }

        int temp=arr[min];
        arr[min]=arr[i];
        arr[i]=temp;
    }
}

// ---------------- STACK ----------------
static class Stack{

    int stack[]=new int[5];
    int top=-1;

    void push(int x){
        if(top==4)
            System.out.println("Stack Overflow");
        else
            stack[++top]=x;
    }

    void pop(){
        if(top==-1)
            System.out.println("Stack Underflow");
        else
            System.out.println("Popped "+stack[top--]);
    }

    void display(){
        for(int i=top;i>=0;i--)
            System.out.print(stack[i]+" ");
        System.out.println();
    }
}

// ---------------- QUEUE ----------------
static class Queue{

    int arr[]=new int[5];
    int front=0,rear=-1;

    void enqueue(int x){
        if(rear==4)
            System.out.println("Queue Full");
        else
            arr[++rear]=x;
    }

    void dequeue(){
        if(front>rear)
            System.out.println("Queue Empty");
        else
            System.out.println("Removed "+arr[front++]);
    }

    void display(){
        for(int i=front;i<=rear;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }
}

// ---------------- LINKED LIST ----------------
static class Node{
    int data;
    Node next;

    Node(int d){
        data=d;
        next=null;
    }
}

static class LinkedList{

    Node head;

    void insert(int data){

        Node newNode=new Node(data);

        if(head==null)
            head=newNode;
        else{

            Node temp=head;

            while(temp.next!=null)
                temp=temp.next;

            temp.next=newNode;
        }
    }

    void display(){

        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }

        System.out.println("NULL");
    }
}

// ---------------- HASHING ----------------
static class HashTable{

    int table[]=new int[10];

    void insert(int key){

        int index=key%10;
        table[index]=key;
    }

    void display(){

        for(int i=0;i<10;i++)
            System.out.println(i+" : "+table[i]);
    }
}

// ---------------- MAIN METHOD ----------------
public static void main(String args[]){

    int arr[]={5,2,9,1,6};

    System.out.println("Original Array:");
    System.out.println(Arrays.toString(arr));

    bubbleSort(arr);

    System.out.println("After Bubble Sort:");
    System.out.println(Arrays.toString(arr));

    int index=linearSearch(arr,6);
    System.out.println("Linear Search result: "+index);

    index=binarySearch(arr,6);
    System.out.println("Binary Search result: "+index);

    // Stack
    Stack s=new Stack();
    s.push(10);
    s.push(20);
    s.push(30);
    System.out.println("Stack:");
    s.display();

    // Queue
    Queue q=new Queue();
    q.enqueue(100);
    q.enqueue(200);
    q.enqueue(300);
    System.out.println("Queue:");
    q.display();

    // Linked List
    LinkedList list=new LinkedList();
    list.insert(1);
    list.insert(2);
    list.insert(3);

    System.out.println("Linked List:");
    list.display();

    // Hash Table
    HashTable h=new HashTable();
    h.insert(25);
    h.insert(35);
    h.insert(45);

    System.out.println("Hash Table:");
    h.display();
}
}