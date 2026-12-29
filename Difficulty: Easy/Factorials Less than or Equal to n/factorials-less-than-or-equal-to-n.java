class Solution {
    public ArrayList<Long> factorialNumbers(long n) {
        ArrayList<Long> list = new ArrayList<>();
        long fact = 1;
                int i = 1;

                while(fact <= n) {
                    list.add(fact);
                    i++;
                    fact = fact * i;
                }

                return list;
        
    }
}