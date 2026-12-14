import java.util.Arrays;

class Solution9 {
    public  static int minMovesToSeat(int[] seats, int[] students) {
        int c=0;
        Arrays.sort(seats);
        Arrays.sort(students);
        for(int i=0;i<students.length;i++){
            int temp =(students[i]-seats[i]);
            if(temp<0){
                temp = -temp;
            }
            c=c+ temp;
        }
        return c;
    }

    static void main() {
        int[] seats = new int[]{3, 1, 5};
        int[] students = new int[]{2, 7, 4};
        System.out.println(minMovesToSeat(seats,students));
    }
}