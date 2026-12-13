import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            long count = 0;
            long axisMoves = 1;

            for(int i=1; i<n; i++){
                char prev = s.charAt(i-1);
                char curr = s.charAt(i);

                if(comeback(prev,curr)){
                    count += axisMoves;
                }

                if(axisCheck(prev) == axisCheck(curr)){
                    axisMoves++;
                }
                else{
                    axisMoves = 1;
                }
            }
            System.out.println(count);
        }
    }

    public static boolean axisCheck(char c){
        return c == 'L' || c == 'R';
    }

    public static boolean comeback(char prev, char curr){
        return (prev == 'L' && curr == 'R') || (prev == 'R' && curr == 'L')
            || (prev == 'U' && curr == 'D') || (prev == 'D' && curr == 'U');
    }
}