package com.example.calculator;

import java.math.BigDecimal;
import java.math.MathContext;

/** Calculator logic. Operations run left to right, like a basic pocket calculator. */
public class Calc {
    private static final MathContext MC = new MathContext(12);
    private BigDecimal total;
    private String op, entry = "0";
    private boolean fresh = true, error;

    public String display() { return error ? "Error" : entry; }

    public void press(String k) {
        if (k.equals("C")) { total = null; op = null; entry = "0"; fresh = true; error = false; return; }
        if (error) return;
        if (k.matches("[0-9]")) {
            if (fresh || entry.equals("0")) entry = k;
            else if (entry.replaceAll("[-.]", "").length() < 12) entry += k;
            fresh = false;
        } else if (k.equals(".")) {
            if (fresh) entry = "0.";
            else if (!entry.contains(".")) entry += ".";
            fresh = false;
        } else if (k.equals("⌫")) {
            if (fresh) return;
            entry = entry.substring(0, entry.length() - 1);
            if (entry.isEmpty() || entry.equals("-")) entry = "0";
        } else if (k.equals("±")) {
            if (new BigDecimal(entry).signum() != 0)
                entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
        } else if (k.equals("%")) {
            entry = format(new BigDecimal(entry).movePointLeft(2));
            fresh = false;
        } else if (k.equals("=")) {
            if (op != null) compute();
            op = null; total = null; fresh = true;
        } else { // + − × ÷
            if (op != null && !fresh) compute();
            if (error) return;
            total = new BigDecimal(entry);
            op = k; fresh = true;
        }
    }

    private void compute() {
        BigDecimal b = new BigDecimal(entry), r;
        switch (op) {
            case "+": r = total.add(b, MC); break;
            case "−": r = total.subtract(b, MC); break;
            case "×": r = total.multiply(b, MC); break;
            default:
                if (b.signum() == 0) { error = true; return; }
                r = total.divide(b, MC);
        }
        entry = format(r);
    }

    private static String format(BigDecimal v) {
        if (v.signum() == 0) return "0";
        v = v.round(MC).stripTrailingZeros();
        String s = v.toPlainString();
        return s.length() > 18 ? v.toString() : s;
    }
}
