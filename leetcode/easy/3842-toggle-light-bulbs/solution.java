class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashSet<Integer> lights = new HashSet<>();

        for(int n : bulbs){

            if(!lights.add(n)){
                lights.remove(n);
            }
        }

        List<Integer> result = new ArrayList<>(lights);

        Collections.sort(result);
        return result;

    }
}