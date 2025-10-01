import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ASD3 {

    public static void main(String[] args) {
        AVLTree avlTree = new AVLTree();
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File(args[0]));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        int index = 0;
        int count = Integer.parseInt(scanner.next());
        while (scanner.hasNext()) {
            avlTree.root = avlTree.insert(avlTree.root, Integer.parseInt(scanner.next()), index++);
        }

        int P = 0;
        int X;
        int shift;
        for (int i = 0; i < count; i++) {
            if (avlTree.root != null) {
                X = avlTree.find(avlTree.root, P).value;
                if (X % 2 != 0) {
                    avlTree.insert(avlTree.root, X - 1, P + 1);
                    shift = X - ((X / avlTree.root.size) * avlTree.root.size);// zapetlanie sie ciagu
                    if (P == avlTree.root.size) {
                        if (shift != 0) {
                            P = shift - 1;
                        } else
                            P--;
                    } else if ((shift + P) > avlTree.root.size - 1) {
                        P = (shift + P) - avlTree.root.size;
                    } else
                        P += shift;
                } else {
                    int X2;
                    if (P + 1 > avlTree.root.size - 1) {
                        X2 = avlTree.find(avlTree.root, 0).value;
                        avlTree.delete(avlTree.root, 0);
                    } else {
                        X2 = avlTree.find(avlTree.root, P + 1).value;
                        avlTree.delete(avlTree.root, P + 1);
                    }
                    if (avlTree.root == null) {
                        break;
                    } else {
                        shift = X2 - ((X2 / avlTree.root.size) * avlTree.root.size);
                        if (P == avlTree.root.size) {
                            if (shift != 0) {
                                P = shift - 1;
                            } else
                                P--;
                        } else if ((shift + P) > avlTree.root.size - 1) {
                            P = (shift + P) - avlTree.root.size;
                        } else {
                            P += shift;
                        }
                    }
                }
            }
        }
        if (avlTree.root != null) {
            myLinkedList list= new myLinkedList();
            avlTree.inOrder(avlTree.root, list);
            listNode nd= list.head;
            for (int i = 0; i < P; i++) {
                nd=nd.next;
            }
            for (int i = 0; i < avlTree.root.size; i++) {
                System.out.print(nd.val+" ");
                if (nd.equals(list.tail))
                    nd=list.head;
                else
                    nd=nd.next;
            }
        }
    }
}
class myLinkedList{
    int size;
    listNode head;
    listNode tail;
    public myLinkedList(){
        size=0;
    }
    void push(int val){
        if (head==null){
            head=new listNode(val);
            tail=head;
        }else{
            tail.next=new listNode(val);
            tail=tail.next;
        }
        size++;
    }
}
class listNode{
    int val;
    listNode next;
    listNode(int v){
        val=v;
        next=null;
    }
}
class Node {
    int value;
    int height;
    int size;
    Node left, right;

    Node(int d) {
        value = d;
        height = 1;
        size = 1;
    }

    @Override
    public String toString() {
        return "" + value;
    }
}

class AVLTree {

    Node root;

    Node find(Node node, int n) {
        if (getSize(node.left) == n) {
            return node;
        } else if (n <= getSize(node.left)) {
            return find(node.left, n);
        } else {
            return find(node.right, n - getSize(node.left) - 1);
        }
    }

    Node rotateRight(Node node) {
        Node leftChild = node.left;
        node.left=leftChild.right;
        leftChild.right=node;
        if (node.equals(root)) {
            root = leftChild;
            root.size = getSize(root.left) + getSize(root.right)+1;
            root.height = max(getHeight(root.left), getHeight(root.right))+1;
        }
        node.height = max(getHeight(node.left), getHeight(node.right))+1;
        node.size = getSize(node.left) + getSize(node.right)+1;
        leftChild.height = max(getHeight(leftChild.left), getHeight(leftChild.right))+1;
        leftChild.size = getSize(leftChild.left) + getSize(leftChild.right)+1;
        return leftChild;
    }

    Node rotateLeft(Node node) {
        Node rightChild = node.right;
        node.right=rightChild.left;
        rightChild.left = node;
        if (node.equals(root)) {
            root = rightChild;
            root.size = getSize(root.left) + getSize(root.right)+1;
            root.height = max(getHeight(root.left), getHeight(root.right))+1;
        }
        node.size = getSize(node.left) + getSize(node.right)+1;
        node.height = max(getHeight(node.left), getHeight(node.right))+1;
        rightChild.size =getSize(rightChild.left) + getSize(rightChild.right)+1;
        rightChild.height = max(getHeight(rightChild.left), getHeight(rightChild.right))+1;
        return rightChild;

    }

    int getBalance(Node node) {
        return node!=null ? getHeight(node.left) - getHeight(node.right) : 0;
    }

    Node insert(Node node, int val, int index) {
        if (node == null)
            return (new Node(val));
        if (index <= getSize(node.left))
            node.left = insert(node.left, val, index);
        else if (index > getSize(node.left))
            node.right = insert(node.right, val, index - getSize(node.left) - 1);

        node.size = getSize(node.left) + getSize(node.right)+1;
        node.height = max(getHeight(node.left), getHeight(node.right))+1;

        int bal = getBalance(node);
        if (bal > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }
        if (bal < -1 && getBalance(node.right) < 0) {
            return rotateLeft(node);
        }
        if (bal > 1 && getBalance(node.left) <= 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bal < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    Node delete(Node node, int index) {
        if (node == null)
            return null;
        if (index < getSize(node.left))
            node.left = delete(node.left, index);
        else if (index > getSize(node.left))
            node.right = delete(node.right, index - getSize(node.left) - 1);
        else {
            Node tmp;
            if ((node.left == null) || (node.right == null)) {
                if (node.left == null)
                    tmp = node.right;
                else
                    tmp = node.left;

                if (tmp == null) {
                    if (node.equals(root)) {
                        root = null;
                    }
                    else {
                        node = null;
                    }
                } else {
                    if (node.equals(root)) {
                        node = tmp;
                        root = node;
                    } else
                        node = tmp;
                }
            } else {
                tmp = find(node.right, 0); //bezposrednio nastepny
                node.value = tmp.value;
                node.right = delete(node.right, 0);
            }
        }
        if (node == null)
            return null;

        node.size = getSize(node.left) + getSize(node.right) + 1;
        node.height = max(getHeight(node.left), getHeight(node.right)) + 1;

        int bal = getBalance(node);

        if (bal > 1 && getBalance(node.left) >= 0)
            return rotateRight(node);

        if (bal < -1 && getBalance(node.right) <= 0)
            return rotateLeft(node);

        if (bal > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        if (bal < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    void inOrder(Node node, myLinkedList list) {
        if (node.left != null) {
            inOrder(node.left, list);
        }
        list.push(node.value);
        if (node.right != null) {
            inOrder(node.right, list);
        }

    }
    int getHeight(Node node) {
        return node != null ? node.height : 0;
    }
    int getSize(Node node) {
        return node != null ? node.size : 0;
    }
    int max(int a, int b) {
        return (a > b) ? a : b;
    }
}