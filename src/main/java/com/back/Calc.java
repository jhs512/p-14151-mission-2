package com.back;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {
    public static int run(String s) {
        // -( 를 -1 * ( 로 변경
        s = s.replace("-(", "-1 * (");

        while (s.contains("(")) {
            int start = s.lastIndexOf("(");
            int end = s.indexOf(")", start); // 괄호 중첩될 수도 있어서 start 뒤의 )를 찾아야 함

            String inner = s.substring(start + 1, end);

            int value = calculate(inner);

            s = s.substring(0, start) + value + s.substring(end + 1);
        }

        return calculate(s);
    }

    public static int calculate(String s){
        List<String> list = new ArrayList<>(Arrays.asList(s.split(" ")));

        for(int i=1;i<list.size();i+=2){
            String str = list.get(i);

            if(str.equals("*") || str.equals("/")){
                int num1 = Integer.parseInt(list.get(i-1));
                int num2 = Integer.parseInt(list.get(i+1));

                int num = str.equals("*") ? num1 * num2 : num1 / num2;

                list.remove(i+1);
                list.remove(i);
                list.remove(i-1);
                list.add(i-1, String.valueOf(num));

                i -= 2;
            }
        }

        int result = Integer.parseInt(list.get(0));;

        for(int i = 1; i < list.size(); i+=2) {
            String str = list.get(i); // result 값에 이미 첫값이 들어가 있으므로 등호가 들어오게 됨
            int num = Integer.parseInt(list.get(i+1));

            if(str.equals("+")) {
                result += num;
            }else if(str.equals("-")) {
                result -= num;
            }
        }
        return result;
    }
}
