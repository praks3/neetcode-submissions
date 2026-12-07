class Solution {
    public int largestRectangleArea(int[] heights) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int maxArea=0;
        for(int i=0;i<heights.length;i++){
            while(!stack.isEmpty() && heights[i]<= heights[stack.peek()]){
                int index = stack.pop();
                int pse = stack.isEmpty()?-1:stack.peek();
                int area = heights[index] * (i - pse -1);
                maxArea= Math.max(area,maxArea);
            }
            stack.push(i);
        }

        while(!stack.isEmpty()){
                int index = stack.pop();
                int nse = heights.length;
                int pse = stack.isEmpty()?-1:stack.peek();
                int area = heights[index] * ( nse - pse -1);
                maxArea= Math.max(area,maxArea);
            }

        return maxArea;
    }
}
