package reading_files;
import java.io.File;
import java.util.*;

public class PlagiarismDemo {
    
    public static void main(String[] args) {
        // Create a Scanner to read user input from the console
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Plagiarism Detection System ===");
        System.out.print("Please enter the full folder path of your documents: ");
        
        // Read the line typed by the user
        String folderPath = scanner.nextLine();
        
        System.out.println("\nReading documents from: " + folderPath);
        System.out.println();
        
        // ========== STEP 1: Read and Preprocess ==========
        List<String[]> allTokens = Reader.read_docs(folderPath);
        
        if (allTokens.isEmpty()) {
            // Note: I suggest checking if the path exists inside Reader.java 
            // but this catches the empty list returned if it fails.
            System.out.println("ERROR: No documents found or path is invalid.");
            scanner.close(); // Clean up the scanner
            return;
        }
        
        // Get document names for the final report
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        List<String> docNames = new ArrayList<>();
        if (files != null) {
            for (File file : files) {
                if (file.getName().endsWith(".txt")) {
                    docNames.add(file.getName().replace(".txt", ""));
                }
            }
        }
        
        // ========== STEP 2: Shingling and Hashing ==========
        int k = 3;
        Shingler shingler = new Shingler(k);
        HashTable hashTable = new HashTable(1000);
        
        List<int[]> allHashedDocs = new ArrayList<>();
        
        for (String[] tokens : allTokens) {
            int[] hashedShingles = shingler.generateHashedShingles(tokens, hashTable);
            allHashedDocs.add(hashedShingles);
        }
        
        // ========== STEP 3: Pairwise Similarity ==========
        Merging merger = new Merging();
        List<Merging.DocPair> results = merger.compareAll(allHashedDocs, shingler);
        
        // ========== STEP 4: Merge Sort ==========
        Merging.DocPair[] resultArray = results.toArray(new Merging.DocPair[0]);
        merger.mergeSort(resultArray, 0, resultArray.length - 1);
        
        // Display Results
        System.out.println("Similarity Results (Highest to Lowest):");
        System.out.println("========================================");

        for (Merging.DocPair pair : resultArray) {
            String doc1Name = docNames.get(pair.docId1);
            String doc2Name = docNames.get(pair.docId2);
            
            // Using the logic already defined in your DocPair.toString() or custom labels
            String label = pair.score > 0.7 ? "HIGH" : (pair.score > 0.3 ? "MODERATE" : "LOW");
            
            System.out.println(doc1Name + " vs " + doc2Name + " similarity result = " 
                               + String.format("%.2f", pair.score) + " [" + label + "]");
        }
        
        // Close the scanner
        scanner.close();
    }
}