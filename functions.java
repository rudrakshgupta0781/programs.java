import java.util.Scanner;
public class functions{

    //input (optional)->function (independent block of code)->output(optional)
    // function to find the freqeuency of 'a'(ASCI code 97 )or 'A'(ASCII CODE 65) in  string 
    //Function name : find a 
    // input paramete : string 
    // output : intege (frequency of a or A in string )

    int findA(String str){
        int freq = 0 ; 
        if(str.equals("")){
            return 0 ; 
        }
        for (int i = 0 ; i < str.length(); i++){
            if (str.charAt(i) == 'a' || str.charAt(i) == 'A'){
                freq++;
            }
        }
        return freq; 
    }
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        functions obj = new functions();
        System.out.println("Enter the string :");
         String  str = sc.nextLine();
        int ans = obj.findA(str);
        System.out.println("The frequency of a or A in the string is :" + ans);
        


    }
};
