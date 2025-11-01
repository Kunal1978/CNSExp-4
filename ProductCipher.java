import java.util.*;

public class ProductCipher {

    // Caesar Cipher Encryption
    public static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26;
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char) ((c - 'A' + shift + 26) % 26 + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char) ((c - 'a' + shift + 26) % 26 + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // Caesar Cipher Decryption
    public static String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, -shift);
    }

    // Columnar Transposition Encryption with matrix printing
    public static String columnarEncrypt(String text, int columns) {
        int rows = (int) Math.ceil((double) text.length() / columns);

        char[][] matrix = new char[rows][columns];
        int k = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (k < text.length()) {
                    matrix[i][j] = text.charAt(k++);
                } else {
                    matrix[i][j] = 'X'; // padding
                }
            }
        }

        System.out.println("\nEncryption Matrix:");
        printMatrix(matrix);

        StringBuilder cipher = new StringBuilder();
        for (int j = 0; j < columns; j++) {
            for (int i = 0; i < rows; i++) {
                cipher.append(matrix[i][j]);
            }
        }
        return cipher.toString();
    }

    // Columnar Transposition Decryption with matrix printing
    public static String columnarDecrypt(String text, int columns) {
        int rows = (int) Math.ceil((double) text.length() / columns);

        char[][] matrix = new char[rows][columns];
        int k = 0;
        for (int j = 0; j < columns; j++) {
            for (int i = 0; i < rows; i++) {
                if (k < text.length()) {
                    matrix[i][j] = text.charAt(k++);
                }
            }
        }

        System.out.println("\nDecryption Matrix:");
        printMatrix(matrix);

        StringBuilder plain = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                plain.append(matrix[i][j]);
            }
        }
        return plain.toString().replaceAll("X+$", "");
    }

    // Helper method to print a matrix
    private static void printMatrix(char[][] matrix) {
        for (char[] row : matrix) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter plaintext: ");
        String plaintext = sc.nextLine().replaceAll("\\s+", "").toUpperCase();

        System.out.print("Enter Caesar shift value: ");
        int shift = sc.nextInt();

        System.out.print("Enter number of columns for transposition: ");
        int columns = sc.nextInt();

        // Encryption process
        String caesarText = caesarEncrypt(plaintext, shift);
        String cipherText = columnarEncrypt(caesarText, columns);

        // Decryption process
        String decryptedCaesarText = columnarDecrypt(cipherText, columns);
        String originalText = caesarDecrypt(decryptedCaesarText, shift);

        // Output
        System.out.println("\n--- ENCRYPTION ---");
        System.out.println("After Caesar Cipher: " + caesarText);
        System.out.println("After Columnar Transposition: " + cipherText);

        System.out.println("\n--- DECRYPTION ---");
        System.out.println("After Reverse Columnar: " + decryptedCaesarText);
        System.out.println("Original Plaintext: " + originalText);

        sc.close();
    }
}