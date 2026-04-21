package com.back;

public class Calc {

    public static int run(String exp) {
        int startAt = 0;
        return calc(exp, startAt)[0];
    }

    private static int[] calc(String exp, Integer startAt) {

        int[] nums = new int[4];
        Integer numTop = 0;
        char[] chars = new char[3];
        Integer charTop = 0;
        boolean isBeforeChar = true;
        boolean isMinus = false;

        int i = startAt;

        for (; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (c == ' ') continue;
            if (c == ')') break;
            if (c >= '0' && c <= '9') {

                int num = c - '0';
                if (isBeforeChar) {
                    nums[numTop] = 0;
                }
                nums[numTop] *= 10;
                nums[numTop] += num;
                isBeforeChar = false;
                continue;
            }
            if (c == '(') {
                int[] r = calc(exp, i + 1);
                nums[numTop] = r[0];
                i = r[1] + 1;
                continue;
            }
            if (isBeforeChar && c == '-') {
                nums[numTop] = 0;
                isBeforeChar = false;
                isMinus = true;
                continue;
            }
            if (isMinus) {
                nums[numTop] *= -1;
                isMinus = false;
            }

            numTop++;

            if (calc(nums, chars, numTop, charTop)) {
                numTop--;
                charTop--;
            }

            chars[charTop++] = c;
            isBeforeChar = true;
        }
        
        if (isMinus) {
            nums[numTop] *= -1;
        }

        numTop++;

        if (calc(nums, chars, numTop, charTop)) {
            numTop--;
            charTop--;
        }

        if (charTop > 0) {
            nums[0] = calc(nums[0], chars[0], nums[1]);
        }

        return new int[]{nums[0], i };
    }

    private static boolean calc(int[] nums, char[] chars, Integer numTop, Integer charTop) {
        if (charTop == 0) return false;
        char beforeChar = chars[charTop - 1];

        if (beforeChar == '*' || beforeChar == '/') {
            nums[numTop - 2] = calc(nums[numTop - 2], beforeChar, nums[numTop - 1]);
            nums[numTop - 1] = nums[numTop];
            chars[charTop - 1] = chars[charTop];

            return true;
        }
        if (charTop > 1) {
            nums[0] = calc(nums[0], chars[0], nums[1]);
            nums[1] = nums[2];
            chars[0] = chars[1];

            return true;

        }

        return false;

    }

    private static int calc(int num1, char op, int num2) {
        if (op == '+') return num1 + num2;
        if (op == '-') return num1 - num2;
        if (op == '*') return num1 * num2;
        return num1 / num2;
    }
}
