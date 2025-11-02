import java.util.*;

class PlayfiarCipher {

    static void toLowerCase(StringBuilder plain) {
        for (int i = 0; i < plain.length(); i++) {
            if (plain.charAt(i) >= 'A' && plain.charAt(i) <= 'Z')
                plain.setCharAt(i, (char)(plain.charAt(i) + 32));
        }
    }

    static void removeSpaces(StringBuilder plain) {
        StringBuilder temp = new StringBuilder();
        for (int i = 0; i < plain.length(); i++) {
            if (plain.charAt(i) != ' ')
                temp.append(plain.charAt(i));
        }
        plain.setLength(0);
        plain.append(temp);
    }

    static void generateKeyTable(StringBuilder key, char[][] keyT) {
        int[] hash = new int[26];
        for (int i = 0; i < key.length(); i++) {
            if (key.charAt(i) != 'j')
                hash[key.charAt(i) - 'a'] = 2;
        }
        hash['j' - 'a'] = 1;

        int r = 0, c = 0;
        for (int i = 0; i < key.length(); i++) {
            if (hash[key.charAt(i) - 'a'] == 2) {
                keyT[r][c++] = key.charAt(i);
                hash[key.charAt(i) - 'a'] = 1;
                if (c == 5) { r++; c = 0; }
            }
        }

        for (int i = 0; i < 26; i++) {
            if (hash[i] == 0) {
                keyT[r][c++] = (char)(i + 'a');
                if (c == 5) { r++; c = 0; }
            }
        }
    }

    static void search(char[][] keyT, char a, char b, int[] arr) {
        if (a == 'j') a = 'i';
        if (b == 'j') b = 'i';

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (keyT[i][j] == a) { arr[0] = i; arr[1] = j; }
                else if (keyT[i][j] == b) { arr[2] = i; arr[3] = j; }
            }
        }
    }

    static int prepare(StringBuilder str) {
        for (int i = 0; i < str.length() - 1; i += 2) {
            if (str.charAt(i) == str.charAt(i + 1))
                str.insert(i + 1, 'x');
        }
        if (str.length() % 2 != 0) str.append('x');
        return str.length();
    }

    static void encrypt(StringBuilder str, char[][] keyT) {
        int[] arr = new int[4];
        for (int i = 0; i < str.length(); i += 2) {
            search(keyT, str.charAt(i), str.charAt(i + 1), arr);
            if (arr[0] == arr[2]) {
                str.setCharAt(i, keyT[arr[0]][(arr[1] + 1) % 5]);
                str.setCharAt(i + 1, keyT[arr[0]][(arr[3] + 1) % 5]);
            }
            else if (arr[1] == arr[3]) {
                str.setCharAt(i, keyT[(arr[0] + 1) % 5][arr[1]]);
                str.setCharAt(i + 1, keyT[(arr[2] + 1) % 5][arr[1]]);
            }
            else {
                str.setCharAt(i, keyT[arr[0]][arr[3]]);
                str.setCharAt(i + 1, keyT[arr[2]][arr[1]]);
            }
        }
    }

    static void decrypt(StringBuilder str, char[][] keyT) {
        int[] arr = new int[4];
        for (int i = 0; i < str.length(); i += 2) {
            search(keyT, str.charAt(i), str.charAt(i + 1), arr);
            if (arr[0] == arr[2]) {
                str.setCharAt(i, keyT[arr[0]][(arr[1] + 4) % 5]);
                str.setCharAt(i + 1, keyT[arr[0]][(arr[3] + 4) % 5]);
            }
            else if (arr[1] == arr[3]) {
                str.setCharAt(i, keyT[(arr[0] + 4) % 5][arr[1]]);
                str.setCharAt(i + 1, keyT[(arr[2] + 4) % 5][arr[1]]);
            }
            else {
                str.setCharAt(i, keyT[arr[0]][arr[3]]);
                str.setCharAt(i + 1, keyT[arr[2]][arr[1]]);
            }
        }
    }

    static void displayKeyTable(char[][] keyT) {
        System.out.println("\n5x5 Key Matrix:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++)
                System.out.print(keyT[i][j] + " ");
            System.out.println();
        }
        System.out.println();
    }

    static void runCipher(StringBuilder text, StringBuilder key) {
        char[][] keyT = new char[5][5];
        removeSpaces(text);
        removeSpaces(key);
        toLowerCase(text);
        toLowerCase(key);
        prepare(text);
        generateKeyTable(key, keyT);
        displayKeyTable(keyT);

        StringBuilder original = new StringBuilder(text.toString());
        encrypt(text, keyT);
        System.out.println("Cipher text: " + text);
        decrypt(text, keyT);
        System.out.println("Decrypted text: " + text);
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {
        Scanner src = new Scanner(System.in);

        // Task 1: Encrypt Your Name using key October
        System.out.print("Enter your name: ");
        StringBuilder name = new StringBuilder(src.nextLine());
        System.out.println("\n--- Encrypting Your Name with Key = October ---");
        runCipher(new StringBuilder(name), new StringBuilder("October"));

        // Task 2: Encrypt "Security" using your name as key
        System.out.println("\n--- Encrypting \"Security\" with Key = Your Name ---");
        runCipher(new StringBuilder("Security"), new StringBuilder(name));

        src.close();
    }
}
