class Solution13 {
    public  static int countAsterisks(String s) {
        int c1=0;
        int c=0;
        char[] arr = s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='|'){
                c1++;
            }
            if(c1%2==0){
                if(arr[i]=='*'){
                    c++;
                }
            }



        }
        return c;
    }

    static void main() {
        String s = "l|*e*et|c**o|*de|";
        System.out.println(countAsterisks(s));
    }
}