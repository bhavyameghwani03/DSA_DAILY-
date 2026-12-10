class Solution6 {
    public  static int largestAltitude(int[] gain) {
        int n = gain.length;
        int [] altitude= new int[n+1];
        altitude[0]=0;
        altitude[1]=gain[0];
        for(int i=1;i<n;i++){
            altitude[i+1]=gain[i] + altitude[i];
        }
        int largest= altitude[0];
        for(int i=1;i<n+1;i++){
            if(altitude[i]>largest){
                largest = altitude[i];
            }
        }
        return largest ;
    }

    static void main() {
        int[] gain = new int[]{-5, 1, 5, 0, -7};
        System.out.println(largestAltitude(gain));

    }
}