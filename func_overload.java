import java.util.Scanner;
        class func_overload{

            int area (int side){
                int ret ; 
                ret = side * side ; 
                return ret ; 
            }
            int area (int l , int b){
                int ret ; 
                ret = l*b ; 
                return ret;
            
            }
        

        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            

            System.out.println("Choose 1 for square and 2 for rectangle ");
            int ch = sc.nextInt();
            func_overload fo = new func_overload();
            if (ch ==1){
                System.out.println("Enter the side of square ");
                int side = sc.nextInt();
                int ans = fo.area(side);
                System.out.println("Area of square is " +ans);
            }
            else {
                System.out.println("Enter the length and breadth of rectangle ");
                int l = sc.nextInt();
                int b = sc.nextInt();
                int ans = fo.area(l, b);
                System.out.println("Area of rectangle is " +ans);
            }

            
        }
    }