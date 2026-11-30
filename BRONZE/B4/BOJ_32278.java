// BOJ_32278_선택 가능성이 가장 높은 자료형

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BOJ_32278 {
    public static void main(String[] args) throws IOException {
        /* ==========input========== */
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long N = Long.parseLong(br.readLine());

        /* ==========sol========== */
        String result = "";

        if(N>=-32768 && N<=32767){
            result = "short";
        }else if(N>=-2147483648L && N<=2147483647L){
            result = "int";
        }else{
            result = "long long";
        }

        /* ==========output========== */
        System.out.println(result);
        br.close();
    }
}
