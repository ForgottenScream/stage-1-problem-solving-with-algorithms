import java.util.Scanner;
public class Submission {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean verbose = true;
        int element;
        Tree tree = new Tree();
        while (true){
            if (verbose){
                System.out.println("1. Insert Element");
                System.out.println("2. Search Element");
                System.out.println("3. Find Maximum");
                System.out.println("4. Find Minimum");
                System.out.println("5. Print Elements in Preorder");
                System.out.println("6. Print Elements in Postorder");
                System.out.println("7. Print Elements in Inorder");
                System.out.println("8. Delete an Element");
                System.out.println("0. Exit");
            }//For Menu
            int instruction = scanner.nextInt();//user input to navigate menu
            switch (instruction) {
                case 1:
                    if (verbose){System.out.print("Insert?: ");}//For Menu
                    element = scanner.nextInt();
                    tree.insert(element);
                    if (verbose){System.out.println("Inserted element: " + element);}//For Menu
                    break;
                case 2:
                    if (verbose){System.out.print("Search for:");}//For Menu
                    element = scanner.nextInt();
                    tree.search(element);
                    break;
                case 3:
                    if (verbose){System.out.println("Finding max node..");}//For Menu
                    tree.max();
                    break;
                case 4:
                    if (verbose){System.out.println("Finding min node...");}//For Menu
                    tree.min();
                    break;
                case 5:
                    if (verbose){System.out.println("Printing in preorder...");}//For Menu
                    tree.preorder(tree.root);
                    break;
                case 6:
                    if (verbose){System.out.println("Printing in postorder...");}//For Menu
                    tree.postorder(tree.root);
                    break;
                case 7:
                    if (verbose){System.out.println("Printing in inorder...");}//For Menu
                    tree.inorder(tree.root);
                    break;
                case 8:
                    if (verbose){System.out.println("Deleting element..");}//For Menu
                    element = scanner.nextInt();
                    tree.delete(element);
                    break;
                case 0:
                    return;
            }
        }
    }
    public static class Node {
        public int value;
        public int count = 1;
        public Node left, right;
    }
    public static class Tree {
        Node root;
        //Insertion
        void insert(int value) {
            root = insert(root, value);
        }
        Node insert(Node node, int value) {
            if (node == null) {
                Node newNode = new Node();
                newNode.value = value;
                return newNode;
            }
            if (value == node.value) {
                node.count++;
            } else if (value > node.value) {
                node.right = insert(node.right, value);
            } else {
                node.left = insert(node.left, value);
            }
            return node;
        }
        //Search
        void search(int value){root = search(root, value);}
        Node search(Node node, int value){
            if (node == null) {
                System.out.println(value + "(0)");
                return null;
            }
            if (value == node.value){
                System.out.println(node.value + "(" + node.count + ")");
                return node;
            }
            if (value > node.value) {
                return search(node.right, value);
            } else {
                return search(node.left, value);
            }
        }
        //Maximum Node
        void max() {
            Node maxNode = findMax(root);
            if (maxNode != null) {
                System.out.println(maxNode.value+"("+maxNode.count+")");
            } else System.out.println("0(0)");
        }
        Node findMax(Node node) {
            if (node == null) {
                return null;
            }
            while (node.right != null) {
                node = node.right; //move down to the right node
            }
            return node;
        }
        //Minimum Node
        void min(){
            Node minNode = findMin(root);
            if (minNode != null){
                System.out.println(minNode.value+"("+minNode.count+")");
            }else System.out.println("0(0)");
        }
        Node findMin(Node node){
            if (node == null){
                return null;
            }
            while(node.left != null){
                node = node.left;
            }
            return node;
        }
        //Traversing through the Tree
        void preorder(Node node){
            if (node != null){
                System.out.print(node.value + "("+node.count+")" + " ");
                preorder(node.left);
                preorder(node.right);
            }
        }
        void postorder(Node node){
            if (node != null) {
                postorder(node.left);
                postorder(node.right);
                System.out.print(node.value + "(" + node.count + ")" + " ");
            }
        }
        void inorder(Node node){
            if (node != null) {
                inorder(node.left);
                System.out.print(node.value + "("+node.count+")" + " ");
                inorder(node.right);
            }
        }
        //Deletion
        void delete(int value) {
            root = delete(root, value);
        }
        Node delete(Node node, int value) {
            if (node == null) return node;
            if (value < node.value) node.left = delete(node.left, value);
            else if (value > node.value) node.right = delete(node.right, value);
            else {
                if (node.count > 1) {
                    node.count--;
                } else {
                    if (node.left == null) return node.right;
                    else if (node.right == null) return node.left;
                    node.value = minValue(node.right);
                    node.right = delete(node.right, node.value);
                }
            }
            return node;
        }
        int minValue(Node root){
            int minVal = root.value;
            while(root.left != null){
                minVal = root.left.value;
                root = root.left;
            }
            return minVal;
        }
    }
}