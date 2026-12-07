class Solution {
    public int largestRectangleArea(int[] heights) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int maxArea=0;
        for(int i=0;i<=heights.length;i++){
            int currHeight = i==heights.length?0:heights[i];
            while(!stack.isEmpty() && currHeight<= heights[stack.peek()]){
                int index = stack.pop();
                int pse = stack.isEmpty()?-1:stack.peek();
                int nse = i==heights.length?heights.length:i;
                int area = heights[index] * (nse - pse -1);
                maxArea= Math.max(area,maxArea);
            }
            stack.push(i);
        }

        return maxArea;
    }
}
