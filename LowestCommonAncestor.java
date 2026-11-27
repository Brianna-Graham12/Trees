
/*
BST Interview Problem
@author Brianna M. Graham
NetID: bmg412

This program finds the lowest common ancestor
of two nodes in a binary search tree.
*/

public class LowestCommonAncestor {

    // Node class
    static class Node {
        int iData;
        Node leftChild;
        Node rightChild;

        public Node(int id) {
            iData = id;
        }
    }

    // Finds the lowest common ancestor
    public static Node LCA(Node root, int p, int q) {

        Node current = root;

        while (current != null) {

            // If both values are smaller, move left
            if (p < current.iData && q < current.iData) {
                current = current.leftChild;
            }

            // If both values are larger, move right
            else if (p > current.iData && q > current.iData) {
                current = current.rightChild;
            }

            // Return the lowest common ancestor
            else {
                return current;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        // Create the binary search tree
        Node root = new Node(7);

        root.leftChild = new Node(3);
        root.rightChild = new Node(9);

        root.leftChild.leftChild = new Node(0);
        root.leftChild.rightChild = new Node(4);

        root.rightChild.leftChild = new Node(8);
        root.rightChild.rightChild = new Node(11);

        root.rightChild.rightChild.rightChild = new Node(12);

        // Test the lowest common ancestor method
        System.out.println("LCA of 0 and 4: " 
            + LCA(root, 0, 4).iData);

        System.out.println("LCA of 8 and 12: " 
            + LCA(root, 8, 12).iData);

        // Edge case 1: LCA is the root
        System.out.println("LCA of 0 and 12: " 
            + LCA(root, 0, 12).iData);

        // Edge case 2: One node is an ancestor of the other
        System.out.println("LCA of 11 and 12: " 
            + LCA(root, 11, 12).iData);

        // Edge case 3: Empty tree
        System.out.println("Empty tree: " 
            + LCA(null, 0, 4));

        // Edge case 4: Single node
        Node single = new Node(7);

        System.out.println("Single node: " 
            + LCA(single, 7, 7).iData);
    }
}

