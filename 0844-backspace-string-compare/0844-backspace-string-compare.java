class Solution {
    public boolean backspaceCompare(String s, String t) {
   
        char[] chars1 = s.toCharArray(); // -> [  '{' , '(' , ')' , '}' ]

        char[] chars2 = t.toCharArray();

        Stack<Character> stack1 = new Stack<>();

        Stack<Character> stack2 = new Stack<>();

        for (int i = 0; i < chars1.length; i++) {

        if(chars1[i]!='#'){
            stack1.push(chars1[i]);
        }
        else {
          if (!stack1.isEmpty()) {
    stack1.pop();
}
        }

        }


        for (int i = 0; i < chars2.length; i++) {

            if(chars2[i]!='#'){
                stack2.push(chars2[i]);
            }
            else {
            if (!stack2.isEmpty()) {
    stack2.pop();
}
            }

        }
        System.out.println(stack1);
        System.out.println(stack2);

        System.out.println(stack1.equals(stack2));
        return stack1.equals(stack2);
    }
}