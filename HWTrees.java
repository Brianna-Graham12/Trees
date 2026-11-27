/*
Homework 7: Binary Search Trees
@author Brianna M. Graham
NetID: bmg412

This program creates a binary search tree that allows
the user to insert, find, delete, and display nodes.
*/

import java.io.*;
import java.util.*;

// Class creates a node that refrences two data values, that refrences left or right children 

class Node{
    //Stores integar value, key
    public int iData;
    //Stores double value 
    public double dData;
    //References left node
    public Node leftChild;
    //References right node 
    public Node rightChild;
}

class Tree{
    //first node of the tree
    private Node root;
    public Tree(){
        root = null;
    }


//Method searches for node using its key.
//Returns null if not found 

public Node find(int key) {

    // Starts at the root
    Node current = root;

    // Continues searching through the tree
    while (current != null) {

        // Returns the node if the key matches
        if (key == current.iData) {
            return current;
        }

        // Moves left if the key is smaller
        if (key < current.iData) {
            current = current.leftChild;
        }

        // Otherwise moves right
        else {
            current = current.rightChild;
        }
    }

    // Returns null if the key does not exist
    return null;
}

/*
Method inserts a new node into the tree 
Based on int value

*/
public void insert(int id, double dd) {

    // Creates a new node and assigns its values
    Node newNode = new Node();
    newNode.iData = id;
    newNode.dData = dd;

    // Makes the new node the root if the tree is empty
    if (root == null) {
        root = newNode;
        return;
    }

    // Starts at the root
    Node current = root;

    // Searches for an available position
    while (true) {

        // Moves left if the value is smaller
        if (id < current.iData) {

            // Inserts the node if the left child is empty
            if (current.leftChild == null) {
                current.leftChild = newNode;
                return;
            }

            current = current.leftChild;
        }

        // Moves right if the value is larger or equal
        else {

            // Inserts the node if the right child is empty
            if (current.rightChild == null) {
                current.rightChild = newNode;
                return;
            }

            current = current.rightChild;
        }
    }
}
/*
Method allows the user to choose which
type of traversal they want to perform.
*/
public void traverse(int traverseType) {

    switch (traverseType) {

        // Performs preorder traversal
        case 1:
            System.out.print("\nPreorder traversal: ");
            preOrder(root);
            break;

        // Performs inorder traversal
        case 2:
            System.out.print("\nInorder traversal: ");
            inOrder(root);
            break;

        // Performs postorder traversal
        case 3:
            System.out.print("\nPostorder traversal: ");
            postOrder(root);
            break;


    }

    System.out.println();

}
//Method recursively transverses the tree
// in order of root, left, and right 
private void preOrder(Node localRoot) {

    // Base case
    if (localRoot == null) {
        return;
    }

    // Prints the current node
    System.out.print(localRoot.iData + " ");

    // Visits the left subtree
    preOrder(localRoot.leftChild);

    // Visits the right subtree
    preOrder(localRoot.rightChild);
}

//Method recursively transverses the tree 
// im order of left,root, and right
private void inOrder(Node localRoot){    
    // Base case
    if (localRoot == null) {
        return;
    }

    // Visits the left subtree
    inOrder(localRoot.leftChild);

    // Prints the current node
    System.out.print(localRoot.iData + " ");

    // Visits the right subtree
    inOrder(localRoot.rightChild);
}

/*
This method recursively traverses the tree
in the order of left, right, and root.
*/
private void postOrder(Node localRoot) {

    // Base case
    if (localRoot == null) {
        return;
    }

    // Visits the left subtree
    postOrder(localRoot.leftChild);

    // Visits the right subtree
    postOrder(localRoot.rightChild);

    // Prints the current node
    System.out.print(localRoot.iData + " ");
}/*
This method calls isBST starting at the root.
*/
public void checkBST() {
    isBST(root);
}

/*
This method checks if the tree follows the
rules of a binary search tree.
*/
private void isBST(Node localRoot) {

    if (valid(localRoot, Long.MIN_VALUE, Long.MAX_VALUE)) {
        System.out.println("The tree is a BST.");
    }

    else {
        System.out.println("The tree is not a BST.");
    }
}

/*
This helper method checks if each node is
within its allowed minimum and maximum values.
*/
private boolean valid(Node node, long min, long max) {

    // Base case
    if (node == null) {
        return true;
    }

    // Checks if the value is outside the allowed range
    if (node.iData < min || node.iData >= max) {
        return false;
    }

    // Recursively checks both subtrees
    return valid(node.leftChild, min, node.iData)
        && valid(node.rightChild, node.iData, max);
}

/*
This method deletes all nodes containing
the given key.
*/
public boolean delete(int key) {

    // Keeps track of whether a node was deleted
    boolean deleted = false;

    // Continues until there are no matching keys
    while (find(key) != null) {

        // Deletes the node and updates the root
        root = deleteOne(root, key);

        deleted = true;
    }

    return deleted;
}

/*
This helper method recursively searches for
and deletes one node at a time.
*/
private Node deleteOne(Node node, int key) {

    // Base case
    if (node == null) {
        return null;
    }

    // Searches the left subtree
    if (key < node.iData) {
        node.leftChild = deleteOne(node.leftChild, key);
    }

    // Searches the right subtree
    else if (key > node.iData) {
        node.rightChild = deleteOne(node.rightChild, key);
    }

    // The matching node was found
    else {

        // Handles a node with no left child
        if (node.leftChild == null) {
            return node.rightChild;
        }

        // Handles a node with no right child
        if (node.rightChild == null) {
            return node.leftChild;
        }

        // Finds the successor if the node has two children
        Node successor = node.rightChild;

        // Finds the smallest value in the right subtree
        while (successor.leftChild != null) {
            successor = successor.leftChild;
        }

        // Replaces the node with the successor's values
        node.iData = successor.iData;
        node.dData = successor.dData;

        // Deletes the original successor
        node.rightChild = deleteOne(
            node.rightChild, successor.iData);
    }

    // Returns the updated node
    return node;
}
/*
This method displays the tree level by level
using a queue.
*/
public void displayTreeLevels() {

    // Checks if the tree is empty
    if (root == null) {
        System.out.println("Tree is empty.");
        return;
    }

    // Creates a queue and adds the root
    Queue<Node> queue = new LinkedList<>();
    queue.add(root);

    // Keeps track of the current level
    int level = 1;

    // Continues until the queue is empty
    while (!queue.isEmpty()) {

        // Gets the number of nodes at the current level
        int count = queue.size();

        System.out.print("Level" + level + ": ");

        // Goes through each node at the current level
        for (int i = 0; i < count; i++) {

            // Removes and prints the first node
            Node current = queue.remove();
            System.out.print(current.iData + " ");

            // Adds the left child if it exists
            if (current.leftChild != null) {
                queue.add(current.leftChild);
            }

            // Adds the right child if it exists
            if (current.rightChild != null) {
                queue.add(current.rightChild);
            }
        }

        // Moves to the next level
        System.out.println();
        level++;
    }
}
/*
This method finds a node using its iData and
dData values and displays its children.
*/
public void displaymyChilds(int id, double dd) {

    // Starts at the root
    Node current = root;

    // Searches for the matching node
    while (current != null) {

        // Checks if both values match
        if (current.iData == id && current.dData == dd) {
            break;
        }

        // Moves left if the value is smaller
        if (id < current.iData) {
            current = current.leftChild;
        }

        // Otherwise moves right
        else {
            current = current.rightChild;
        }
    }

    // Checks if the node was not found
    if (current == null) {
        System.out.println("Node not found.");
        return;
    }

    // Displays the left child if it exists
    if (current.leftChild != null) {
        System.out.println("Left child: "
            + current.leftChild.iData + " "
            + current.leftChild.dData);
    }

    else {
        System.out.println("No left child.");
    }

    // Displays the right child if it exists
    if (current.rightChild != null) {
        System.out.println("Right child: "
            + current.rightChild.iData + " "
            + current.rightChild.dData);
    }

    else {
        System.out.println("No right child.");
    }
}
/*
This method displays all the leaves in the tree.
*/
public void displayLeaves() {

    // Starts the recursive method at the root
    displayLeaves(root);
}

/*
This helper method recursively searches for
nodes that do not have children.
*/
private void displayLeaves(Node node) {

    // Base case
    if (node == null) {
        return;
    }

    // Checks if the node is a leaf
    if (node.leftChild == null && node.rightChild == null) {

        // Prints the leaf's values
        System.out.println(node.iData + " " + node.dData);
    }

    else {

        // Searches the left subtree
        displayLeaves(node.leftChild);
 
        // Searches the right subtree
        displayLeaves(node.rightChild);
    }
}
}
/*
This class tests all the methods in the Tree class
by allowing the user to select an option from the menu.
*/
class HWTrees {
    public static void main(String[] args) throws IOException {

        int value;

        // Creates a new tree
        Tree theTree = new Tree();

        // Inserts the original nodes into the tree
        theTree.insert(50, 1.5);
        theTree.insert(25, 1.2);
        theTree.insert(75, 1.7);
        theTree.insert(12, 1.5);
        theTree.insert(37, 1.2);
        theTree.insert(43, 1.7);
        theTree.insert(30, 1.5);
        theTree.insert(33, 1.2);
        theTree.insert(87, 1.7);
        theTree.insert(93, 1.5);
        theTree.insert(97, 1.5);

        // Creates a scanner for user input
        Scanner input = new Scanner(System.in);

        // Repeats the menu until the user enters 0
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Traverse");
            System.out.println("2. isBST");
            System.out.println("3. Delete");
            System.out.println("4. Display Tree by Levels");
            System.out.println("5. Display my Childs");
            System.out.println("6. Insert a New Node");
            System.out.println("7. Display All the Leaves");
            System.out.println("8. Find");
            System.out.println("0. Exit");

            // Receives the user's choice
            System.out.print("Enter your choice: ");
            value = input.nextInt();

            switch (value) {

                case 1:
                    // Allows the user to choose a traversal
                    System.out.println("1. Preorder");
                    System.out.println("2. Inorder");
                    System.out.println("3. Postorder");

                    int type = input.nextInt();
                    theTree.traverse(type);
                    break;

                case 2:
                    // Checks if the tree is a BST
                    theTree.checkBST();
                    break;

                case 3:
                    // Receives the key to delete
                    System.out.print("Enter key: ");
                    int key = input.nextInt();

                    if (theTree.delete(key)) {
                        System.out.println("Node deleted.");
                    }
                    else {
                        System.out.println("Node not found.");
                    }
                    break;

                case 4:
                    // Displays the levels of the tree
                    theTree.displayTreeLevels();
                    break;

                case 5:
                    // Receives the values of the node
                    System.out.print("Enter iData: ");
                    int id = input.nextInt();

                    System.out.print("Enter dData: ");
                    double dd = input.nextDouble();

                    // Displays the children
                    theTree.displaymyChilds(id, dd);
                    break;

                case 6:
                    // Receives the values of the new node
                    System.out.print("Enter iData: ");
                    int newId = input.nextInt();

                    System.out.print("Enter dData: ");
                    double newDd = input.nextDouble();

                    // Inserts the new node
                    theTree.insert(newId, newDd);
                    break;

                case 7:
                    // Displays all the leaves
                    theTree.displayLeaves();
                    break;

                case 8:
                    // Searches for a node
                    System.out.print("Enter key: ");
                    Node found = theTree.find(input.nextInt());

                    if (found != null) {
                        System.out.println(found.iData + " "
                            + found.dData);
                    }
                    else {
                        System.out.println("Node not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (value != 0);

        // Closes the scanner
        input.close();
    }
}
