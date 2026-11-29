// BOJ_13580_Andando no tempo

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_13580 {
    public static void main(String[] args) throws IOException {
        /* ==========input========== */
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        /* ==========sol========== */
        String result = "N";

        if(A==B || B==C || A==C){
            result = "S";
        }else if(A+B==C || A+C==B || B+C==A){
            result = "S";
        }

        /* ==========output========== */
        System.out.println(result);
        br.close();
    }
}
