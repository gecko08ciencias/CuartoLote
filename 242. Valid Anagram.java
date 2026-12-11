//242. Valid Anagram
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] conteo = new int[26];

        for (int i = 0; i < s.length(); i++) {

          
            switch (s.charAt(i)) {
                case 'a': conteo[0]++; break;
                case 'b': conteo[1]++; break;
                case 'c': conteo[2]++; break;
                case 'd': conteo[3]++; break;
                case 'e': conteo[4]++; break;
                case 'f': conteo[5]++; break;
                case 'g': conteo[6]++; break;
                case 'h': conteo[7]++; break;
                case 'i': conteo[8]++; break;
                case 'j': conteo[9]++; break;
                case 'k': conteo[10]++; break;
                case 'l': conteo[11]++; break;
                case 'm': conteo[12]++; break;
                case 'n': conteo[13]++; break;
                case 'o': conteo[14]++; break;
                case 'p': conteo[15]++; break;
                case 'q': conteo[16]++; break;
                case 'r': conteo[17]++; break;
                case 's': conteo[18]++; break;
                case 't': conteo[19]++; break;
                case 'u': conteo[20]++; break;
                case 'v': conteo[21]++; break;
                case 'w': conteo[22]++; break;
                case 'x': conteo[23]++; break;
                case 'y': conteo[24]++; break;
                case 'z': conteo[25]++; break;
            }

            switch (t.charAt(i)) {
                case 'a': conteo[0]--; break;
                case 'b': conteo[1]--; break;
                case 'c': conteo[2]--; break;
                case 'd': conteo[3]--; break;
                case 'e': conteo[4]--; break;
                case 'f': conteo[5]--; break;
                case 'g': conteo[6]--; break;
                case 'h': conteo[7]--; break;
                case 'i': conteo[8]--; break;
                case 'j': conteo[9]--; break;
                case 'k': conteo[10]--; break;
                case 'l': conteo[11]--; break;
                case 'm': conteo[12]--; break;
                case 'n': conteo[13]--; break;
                case 'o': conteo[14]--; break;
                case 'p': conteo[15]--; break;
                case 'q': conteo[16]--; break;
                case 'r': conteo[17]--; break;
                case 's': conteo[18]--; break;
                case 't': conteo[19]--; break;
                case 'u': conteo[20]--; break;
                case 'v': conteo[21]--; break;
                case 'w': conteo[22]--; break;
                case 'x': conteo[23]--; break;
                case 'y': conteo[24]--; break;
                case 'z': conteo[25]--; break;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (conteo[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
