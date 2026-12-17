class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(String token : tokens){
            
            if(!token.equals("+") && !token.equals("-") && !token.equals("*") && !token.equals("/") ){
                stack.push(Integer.parseInt(token));
                continue;
            }

            int second = stack.pop();
            int first = stack.pop();
            
            if(token.equals("+")){
                stack.push (first + second ); 
            }
            if(token.equals("-")){
                stack.push(first - second ); 
            }
            if(token.equals("*")){
                stack.push(first * second); 
            }
            if(token.equals("/")){
                stack.push(first / second); 
            }
        }
        return stack.pop();
    }
}
