public class Searching {
    public static <T> int linearSearch(T [] arr,T key){
        for(int i=0;i< arr.length;i++){
            if(arr[i].equals(key)){
                return i;
            }
        }
        return -1;
    }

    public static <T extends Comparable<T> >int BinarySearch(T [] arr,T key){
        int low=0;
        int high= arr.length-1;

        while (low<=high){
            int mid=low+(high-low)/2;
            int res=key.compareTo(arr[mid]);
            
            if(res == 0){
                return mid;
            } else if (res > 0) {
                low=mid + 1;
            }else{
                high=mid-1;
            }

        }
        return -1;
    }
}
