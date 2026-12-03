class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack();
        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int lastElement = stack.pop();
                int secondlastElement = stack.pop();
                int res = performOperation(token, secondlastElement,lastElement );
                stack.push(res);
            }
        }
        return stack.pop();
    }

    public int performOperation(String operation, int el1, int el2) {
        switch (operation) {
            case "+":
                return el1 + el2;
            case "-":
                return el1 - el2;
            case "*":
                return el1 * el2;
            case "/":
                return el1 / el2;
            default:
                return 0;
        }
    }
}
