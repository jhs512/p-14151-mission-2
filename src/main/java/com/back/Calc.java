package com.back;

public class Calc {
    public static int run(String expression) {
        while (expression.contains("(")) {
            int end = expression.indexOf(")");
            int start = expression.lastIndexOf("(", end);
            String subExpr = expression.substring(start + 1, end);
            int subResult = run(subExpr);
            expression = expression.substring(0, start) + subResult + expression.substring(end +1);}

        int result = 0;

        String expr = expression.replaceAll("(?<=\\d)\\s*-\\s*", "+ -");
        String[] exprBits = expr.split("\\+");

        for (int i = 0; i < exprBits.length; i++) {
            String bit = exprBits[i].trim();

            if (bit.contains("*")) {
                String[] numbers = bit.split("\\*");
                int subNumber = 1;
                for (String number : numbers) {
                    subNumber *= Integer.parseInt(number.trim());
                }
                result += subNumber;
            } else {
                result += Integer.parseInt(bit);

            }
        }
            return result;
    }
}
