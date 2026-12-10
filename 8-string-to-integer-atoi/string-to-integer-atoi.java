class Solution {
    public int myAtoi(String s) {
    int i = 0, n = s.length();

    // 1. Skip leading whitespace
    while (i < n && s.charAt(i) == ' ') i++;

    // 2. Handle sign
    int sign = 1;
    if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
        sign = s.charAt(i) == '-' ? -1 : 1;
        i++;
    }

    // 3. Convert digits with overflow check
    long result = 0;
    while (i < n && Character.isDigit(s.charAt(i))) {
        result = result * 10 + (s.charAt(i) - '0');

        // 4. Clamp to 32-bit range early
        if (result > Integer.MAX_VALUE)
            return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;

        i++;
    }

    return (int)(sign * result);
}   
}