import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ASD4 {

    static class myLinkedList{
        int size;
        listNode head;
        listNode tail;
        public myLinkedList(){
            size=0;
        }
        void push(Node val){
            if (head==null){
                head= new listNode(val);
                tail=head;
            }else{
                tail.next= new listNode(val);
                tail=tail.next;
            }
            size++;
        }
    }
    static class listNode{
        Node nd;
        listNode next;
        listNode(Node nd){
            this.nd=nd;
            next=null;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        int cc=0;
        Scanner sc = new Scanner(new File(args[0]));
        myLinkedList ll = new myLinkedList();
        while (sc.hasNext()) {
            Node nd = new Node(sc.next().charAt(0), sc.nextInt());
            ll.push(nd);
            cc++;
        }
        minHeap mh= new minHeap(cc);
        listNode a =ll.head;
        while (a.next!=null){
            mh.insert(a.nd);
            a=a.next;
        }
        mh.insert(a.nd);

        Node root = null;
        if(mh.size==1){
            root=mh.peek();
            result(root,"0");
        }else {
            while (mh.size > 1) {
                Node nd1 = mh.peek();
                mh.remove();
                Node nd2 = mh.peek();
                mh.remove();

                Node tmp = new Node();
                tmp.val = nd1.val + nd2.val;
                tmp.left = nd1;
                tmp.right = nd2;
                root = tmp;
                mh.insert(tmp);
            }
            result(root, "");
        }
    }
    static void result(Node nd, String str){
        if (nd==null)
            return;
        if (nd.left==null&&nd.right==null) {
            System.out.println(nd.charac + " " + str);
            return;
        }

        result(nd.left,str+"0");
        result(nd.right,str+"1");
    }

    static class Node {
        int val;
        char charac;
        Node left;
        Node right;

        public Node() {
        }

        public Node(char character, int value) {
            this.val = value;
            this.charac = character;
        }

    }
    static class minHeap{
        Node[] arr;
        int size;
        int max;
        public minHeap(int cc){
            this.size=0;
            this.max=cc;
            arr= new Node[this.max+1];

        }

        void swap(int child, int parent) {
            Node tmp = arr[child];
            arr[child] = arr[parent];
            arr[parent] = tmp;


        }
        public void insert(Node nd){
            arr[++size]=nd;
            int tmp=size;
            while (tmp>1&&arr[tmp].val<arr[parent(tmp)].val){
                swap(tmp,parent(tmp));
                tmp=parent(tmp);
            }
        }
        public void sort(int pos){
            if (pos>(size/2)&&pos<=size){
                return;
            }
            int leftPos= leftChild(pos);
            int rightPos= rightChild(pos);

            int smallestChildPos=leftPos;
            if (rightPos<=size&&arr[rightPos].val<arr[leftPos].val)
                smallestChildPos=rightPos;

            if (arr[pos].val>arr[smallestChildPos].val){
                swap(pos,smallestChildPos);
                sort(smallestChildPos);
            }
        }
        public void remove() {
            arr[1] = arr[size--];
            sort(1);
        }
        public Node peek() {
            return arr[1];
        }
        private int parent(int pos) { return pos / 2; }

        private int leftChild(int pos) { return (2 * pos); }

        private int rightChild(int pos)
        {
            return (2 * pos) + 1;
        }
    }
}
