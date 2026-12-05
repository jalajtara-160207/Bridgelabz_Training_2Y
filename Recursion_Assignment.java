import java.util.*;
public class Recursion_Assignment
{
    // Represents a file or directory
    static class FileNode {
        String name;
        int size;
        boolean isDirectory;
        List<FileNode> children;
        // Constructor
        FileNode(String name, int size, boolean isDirectory) {
            this.name = name;
            this.size = size;
            this.isDirectory = isDirectory;
            this.children = new ArrayList<>();
        }
        // Add a file or subdirectory
        void addChild(FileNode child) {
            children.add(child);
        }
    }
    // Recursive function to calculate total directory size
    static int calculateSize(FileNode node) {
        // Base Case: If the node is a file, return its size
        if (!node.isDirectory) {
            System.out.println("File: " + node.name +
                    " -> Size: " + node.size + " KB");
            return node.size;
        }
        // Recursive Case: If the node is a directory
        int totalSize = 0;
        System.out.println("\nEntering Directory: " + node.name);
        // Visit each file and subdirectory
        for (FileNode child : node.children) {
            totalSize += calculateSize(child);
        }
        System.out.println("Returning from Directory: " +
                node.name + " -> Total Size: " + totalSize + " KB");
        return totalSize;
    }
    public static void main(String[] args) {
        // Creating the main project directory
        FileNode project = new FileNode("project", 0, true);
        // Creating src directory
        FileNode src = new FileNode("src", 0, true);
        src.addChild(new FileNode("main.java", 100, false));
        src.addChild(new FileNode("utils.java", 50, false));
        // Creating docs directory
        FileNode docs = new FileNode("docs", 0, true);
        docs.addChild(new FileNode("readme.txt", 10, false));
        // Creating guides subdirectory
        FileNode guides = new FileNode("guides", 0, true);
        guides.addChild(new FileNode("setup.pdf", 200, false));
        // Adding guides to docs
        docs.addChild(guides);
        // Creating config.xml file
        FileNode config = new FileNode("config.xml", 20, false);
        // Building the directory structure
        project.addChild(src);
        project.addChild(docs);
        project.addChild(config);
        // Calculating total directory size
        System.out.println("================================");
        System.out.println(" DIRECTORY SIZE CALCULATOR");
        System.out.println("================================");
        int totalSize = calculateSize(project);
        System.out.println("\n================================");
        System.out.println("Total Directory Size: " + totalSize + " KB");
        System.out.println("================================");
    }
}