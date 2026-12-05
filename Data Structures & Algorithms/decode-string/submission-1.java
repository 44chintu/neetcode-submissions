class Solution {
    public String decodeString(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Integer> nums = new Stack<>();
        Stack<String> chr = new Stack<>();

        int l=0;
        while(l<s.length()){
            int val = 0;
            while(Character.isDigit(s.charAt(l))){
                val = val*10+s.charAt(l)-'0';
                l++;
            }
            if(val!=0){
                nums.push(val);
            }
            if(s.charAt(l)==']'){
                StringBuilder temp = new StringBuilder();
                while(!chr.isEmpty() && !chr.peek().equals("[")){
                    temp.append(chr.pop());
                }
                if(!chr.isEmpty()){
                    chr.pop();
                }
                int times = nums.pop();
                for(int i=1;i<=times;i++){
                    chr.push(temp.toString());
                }
            }
            else{
                chr.push(s.charAt(l)+"");
            }
            l++;
        }
        while(!chr.isEmpty()){
            sb.append(chr.pop());
        }
        return sb.reverse().toString();
    }
}