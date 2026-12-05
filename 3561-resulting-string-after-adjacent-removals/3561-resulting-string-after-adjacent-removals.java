class Solution {

    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            if (!st.isEmpty()) {

                char top = st.peek();
                int diff = Math.abs(top - curr);

                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(curr);
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}