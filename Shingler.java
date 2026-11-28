package reading_files;

public class Shingler {

    // size of each shingle (k words together)
    private int k;

    // constructor to set initial k value
    public Shingler(int k) {
        this.k = k;
    }

    // change k later if needed
    public void setK(int k) {
        this.k = k;
    }

    // get current k value
    public int getK() {
        return k;
    }

    // create shingles (k-word sequences) from tokens
    public String[] generateShingles(String[] tokens) {
        int n = tokens.length;

        // if not enough words, return empty
        if (n < k) {
            return new String[0];
        }

        String[] shingles = new String[n - k + 1];

        // slide window of size k
        for (int i = 0; i <= n - k; i++) {
            shingles[i] = createShingle(tokens, i);
        }

        return shingles;
    }

    // build one shingle starting from a position
    private String createShingle(String[] tokens, int start) {
        StringBuilder shingle = new StringBuilder();

        // combine k words together
        for (int j = 0; j < k; j++) {
            shingle.append(tokens[start + j]);
            if (j != k - 1) {
                shingle.append(" "); // add space between words
            }
        }

        return shingle.toString();
    }

    // convert shingles into hash values using custom hash table
    public int[] generateHashedShingles(String[] tokens, HashTable hashTable) {
        String[] shingles = generateShingles(tokens);
        int[] hashed = new int[shingles.length];

        for (int i = 0; i < shingles.length; i++) {
            // 1. Use Java's hashCode or a custom rolling hash to get a unique integer
            int fingerprint = Math.abs(shingles[i].hashCode()); 
            
            // 2. Store it in your teammate's HashTable
            hashTable.insert(shingles[i], fingerprint);
            
            // 3. Assign it to your hashed array
            hashed[i] = fingerprint;
        }

        return hashed;
    }

    // print shingles (useful for testing)
    public void printShingles(String[] shingles) {
        for (String s : shingles) {
            System.out.println(s);
        }
    }

    // calculate similarity between two documents
    public double jaccardSimilarity(int[] doc1, int[] doc2) {

        // using a HashSet to speed up lookup instead of comparing every pair
        // this reduces time complexity from O(n^2) to O(n)
        java.util.HashSet<Integer> set1 = new java.util.HashSet<>();
        java.util.HashSet<Integer> set2 = new java.util.HashSet<>();

        // add all elements of first document into the set (duplicates removed automatically)
        for (int value : doc1) {
            set1.add(value);
        }

        // add all elements of second document into the set (duplicates removed automatically)
        for (int value : doc2) {
            set2.add(value);
        }

        int intersection = 0;

        // check how many elements of set2 exist in set1
        for (int value : set1) {
            if (set2.contains(value)) {
                intersection++;
            }
        }

        // union = total unique elements across both documents (set sizes, not original lengths)
        int union = set1.size() + set2.size() - intersection;

        // avoid division by zero
        if (union == 0) return 0;

        // return similarity score
        return (double) intersection / union;
    }

}