package datastructures;

import models.EmergencyRequest;
import java.util.*;


public class AVLTree {
    private AVLNode root;
    private int size;

    public AVLTree() {
        this.root = null;
        this.size = 0;
    }

    
    public void insert(EmergencyRequest request) {
        root = insertNode(root, request);
        size++;
    }

    private AVLNode insertNode(AVLNode node, EmergencyRequest request) {
    
        if (node == null) {
            return new AVLNode(request);
        }

        int comparison = compareRequests(request, node.getRequest());

        if (comparison < 0) {
            node.setLeft(insertNode(node.getLeft(), request));
        } else {
            node.setRight(insertNode(node.getRight(), request));
        }

    
        node.setHeight(1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight())));

        
        return balance(node);
    }

    
    public EmergencyRequest removeHighestPriority() {
        if (root == null) {
            return null;
        }

        
        AVLNode current = root;
        AVLNode parent = null;

        while (current.getLeft() != null) {
            parent = current;
            current = current.getLeft();
        }

        EmergencyRequest highestPriority = current.getRequest();

        
        if (parent == null) {
        
            root = deleteNode(root, highestPriority);
        } else {
            root = deleteNode(root, highestPriority);
        }

        size--;
        return highestPriority;
    }

   
    public void remove(EmergencyRequest request) {
        root = deleteNode(root, request);
        size--;
    }

    private AVLNode deleteNode(AVLNode node, EmergencyRequest request) {
        if (node == null) {
            return null;
        }

        int comparison = compareRequests(request, node.getRequest());

        if (comparison < 0) {
            node.setLeft(deleteNode(node.getLeft(), request));
        } else if (comparison > 0) {
            node.setRight(deleteNode(node.getRight(), request));
        } else {
            // Node found, perform deletion
            if (node.getLeft() == null) {
                return node.getRight();
            } else if (node.getRight() == null) {
                return node.getLeft();
            }

        
            AVLNode minRight = findMin(node.getRight());
            node.request = minRight.getRequest();
            node.setRight(deleteNode(node.getRight(), minRight.getRequest()));
        }

        
        node.setHeight(1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight())));

        
        return balance(node);
    }

    private AVLNode findMin(AVLNode node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    private AVLNode balance(AVLNode node) {
        int balanceFactor = getBalanceFactor(node);

        
        if (balanceFactor > 1) {
            if (getBalanceFactor(node.getLeft()) < 0) {
                node.setLeft(rotateLeft(node.getLeft())); 
            }
            return rotateRight(node); 
        }

        
        if (balanceFactor < -1) {
            if (getBalanceFactor(node.getRight()) > 0) {
                node.setRight(rotateRight(node.getRight()));
            }
            return rotateLeft(node); 
        }

        return node;
    }

    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.getLeft();
        AVLNode T2 = x.getRight();

        x.setRight(y);
        y.setLeft(T2);

        y.setHeight(1 + Math.max(getHeight(y.getLeft()), getHeight(y.getRight())));
        x.setHeight(1 + Math.max(getHeight(x.getLeft()), getHeight(x.getRight())));

        return x;
    }

    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.getRight();
        AVLNode T2 = y.getLeft();

        y.setLeft(x);
        x.setRight(T2);

        x.setHeight(1 + Math.max(getHeight(x.getLeft()), getHeight(x.getRight())));
        y.setHeight(1 + Math.max(getHeight(y.getLeft()), getHeight(y.getRight())));

        return y;
    }

    private int getHeight(AVLNode node) {
        return node == null ? 0 : node.getHeight();
    }

    private int getBalanceFactor(AVLNode node) {
        return node == null ? 0 : getHeight(node.getLeft()) - getHeight(node.getRight());
    }

    
    private int compareRequests(EmergencyRequest req1, EmergencyRequest req2) {
        
        int priorityComparison = Integer.compare(req1.getPriorityValue(), req2.getPriorityValue());

        if (priorityComparison != 0) {
            return priorityComparison;
        }

    
        return req1.getTimestamp().compareTo(req2.getTimestamp());
    }

    
    public EmergencyRequest peekHighestPriority() {
        if (root == null) {
            return null;
        }

        AVLNode current = root;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }

        return current.getRequest();
    }

    public List<EmergencyRequest> getAllRequestsInOrder() {
        List<EmergencyRequest> requests = new ArrayList<>();
        inorderTraversal(root, requests);
        return requests;
    }

    private void inorderTraversal(AVLNode node, List<EmergencyRequest> requests) {
        if (node != null) {
            inorderTraversal(node.getLeft(), requests);
            requests.add(node.getRequest());
            inorderTraversal(node.getRight(), requests);
        }
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
