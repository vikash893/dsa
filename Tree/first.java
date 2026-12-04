package Tree;

class Tree {

    int data;
    Tree left;
    Tree right;

    Tree(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class first {

    public static void main(String[] args) {

        Tree root = new Tree(10);

        root.left = new Tree(20);
        root.right = new Tree(30);

        System.out.println(root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.data);
    }
}