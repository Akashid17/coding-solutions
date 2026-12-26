class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> lights = new ArrayList<>();

        for(int i = 0; i < bulbs.size(); i++)
        {
            int n = bulbs.get(i);
            
            if(lights.contains(n)){
                lights.remove(lights.indexOf(n));
            }else{
                lights.add(n);
            }

            
            
        }

        lights.sort(null);
        
        return lights;
    }
}