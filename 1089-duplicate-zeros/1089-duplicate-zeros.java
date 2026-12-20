class Solution {
    public void duplicateZeros(int[] arr) {
        int j=0;
        int[] temp = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(j<arr.length){
                if(arr[i]==0){
                    temp[j++]=arr[i];
                    if(j<arr.length) temp[j++]=0;
                }else temp[j++]=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=temp[i];
        }
    }
}