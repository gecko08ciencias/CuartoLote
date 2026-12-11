//278. First Bad Version
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int izq = 1;
        int der = n;

        while (izq < der) {
            int medio = izq + (der - izq) / 2;

            if (isBadVersion(medio)) {
                der = medio;        
            } else {
                izq = medio + 1;    
            }
        }

        return izq;
    }
}
