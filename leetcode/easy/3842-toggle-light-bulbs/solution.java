import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> lights = new HashSet<>();

        for (int n : bulbs) {

            if (!lights.add(n)) {
                lights.remove(n);
            }
        }

        List<Integer> result = new ArrayList<>(lights);

        result.sort(null);

        return result;
    }
}
