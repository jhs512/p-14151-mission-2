package com.back;

public class Calc {
    public static int run(String expression) {

        String[] a = expression.split(" ");

        int result = 0;


            for (int j = 1; j < a.length-1; j+=2) {
                if(a[j] != null && a[j - 1] != null && a[j + 1] != null
                        && a[j].equals("*")
                        && !a[j - 1].contains("-(")
                        && !a[j - 1].contains("(")
                        && !a[j - 1].contains(")")
                        && !a[j + 1].contains("-(")
                        && !a[j + 1].contains("(")
                        && !a[j + 1].contains(")")){
                    result = Integer.parseInt(a[j-1]) * Integer.parseInt(a[j+1]);
                    a[j-1] = null;
                    a[j] = null;
                    a[j+1] = result+"";
                }else if(a[j-1].contains("(") && !a[j-1].contains("-(") && !a[j+1].contains("(")){
                    a[j - 1] = a[j - 1].replace("(", "");
                    a[j + 1] = a[j + 1].replace(")", "");
                    if (a[j].equals("+")) {
                        result = Integer.parseInt(a[j-1]) + Integer.parseInt(a[j+1]);
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    } else if (a[j].equals("-")) {
                        result = Integer.parseInt(a[j-1]) - Integer.parseInt(a[j+1]);
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    } else if (a[j].equals("*")) {
                        result = Integer.parseInt(a[j-1]) * Integer.parseInt(a[j+1]);
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    }
                }else if(a[j-1].contains("-(")){
                    a[j - 1] = a[j - 1].replace("-(", "");
                    a[j + 1] = a[j + 1].replace(")", "");
                    if (a[j].equals("+")) {
                        result = 0 - (Integer.parseInt(a[j-1]) + Integer.parseInt(a[j+1]));
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    } else if (a[j].equals("-")) {
                        result = 0 - (Integer.parseInt(a[j-1]) - Integer.parseInt(a[j+1]));
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    } else if (a[j].equals("*")) {
                        result = 0 - (Integer.parseInt(a[j-1]) * Integer.parseInt(a[j+1]));
                        a[j-1] = null;
                        a[j] = null;
                        a[j+1] = result+"";
                    }
                } else if(a[j-1].contains("(") && a[j+1].contains("(")){
                    a[j - 1] = a[j - 1].replace("(", "");
                }
            }


        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != null) {
                count++;
            }
        }
        String[] b = new String[count];

        int idx = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != null) {
                b[idx] = a[i];
                idx++;
            }
        }

        for (int i = 0; i < b.length-2; i+=2) {
            if(b[i+1].equals("+")){
                result = Integer.parseInt(b[i]) + Integer.parseInt(b[i+2]);
                b[i+2] = result+"";
            }else if(b[i+1].equals("-")){
                result = Integer.parseInt(b[i]) - Integer.parseInt(b[i+2]);
                b[i+2] = result+"";
            } else if(b[i+1].equals("*")){
                result = Integer.parseInt(b[i]) * Integer.parseInt(b[i+2]);
                b[i+2] = result+"";
            }
        }

        return result;
    }
}
