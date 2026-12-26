class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new HashSet<>();
        for(int b: bulbs){
            if(!on.add(b)){
                on.remove(b);
            }
        }
        List<Integer> result = new ArrayList<>(on);
        Collections.sort(result);
        return result;
    }
}