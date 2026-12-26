import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> lights = new TreeSet<>();

        for (int n : bulbs) {

            if (!lights.add(n)) {
                lights.remove(n);
            }
        }

        return new ArrayList<>(lights);
    }
}
