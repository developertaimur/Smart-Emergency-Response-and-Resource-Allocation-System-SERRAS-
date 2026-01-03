package datastructures;

import models.EmergencyRequest;

public class AVLNode {
    EmergencyRequest request;
    int height;
    AVLNode left;
    AVLNode right;

    public AVLNode(EmergencyRequest request) {
        this.request = request;
        this.height = 1;
        this.left = null;
        this.right = null;
    }

    public EmergencyRequest getRequest() {
        return request;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public AVLNode getLeft() {
        return left;
    }

    public void setLeft(AVLNode left) {
        this.left = left;
    }

    public AVLNode getRight() {
        return right;
    }

    public void setRight(AVLNode right) {
        this.right = right;
    }
}
