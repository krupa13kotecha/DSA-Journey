//FIND SUBSETS IN AN ARRAY
public class findSubsets {
    public static void Subsets(String str , String ans , int i){
        //base case
        if (i==str.length()){
            System.out.println("null");
            return;
        }else{
            System.out.println(ans);

        }

        //YES CHOICE
        Subsets(str, ans+str.charAt(i), i+1);
        //NO CHOICE
        Subsets(str, ans, i+1);
    }
    public static void main(String args[]){
        String str = "abc";
        Subsets(str, "", 0);
    }
}
