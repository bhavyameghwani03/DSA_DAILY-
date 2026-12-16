class Solution14 {
    public  static int percentageLetter(String s, char letter) {
        int ans =0;
        int k=0;
        char[] c = s.toCharArray();
        int n = c.length;
        for(int i=0;i<n;i++){
            if(c[i]==letter){
                k++;
            }
        }
        return (k*100)/n;
    }

    static void main() {
        String s = "foobar";
        char letter = 'o';
        System.out.println(percentageLetter(s,letter));
    }
}