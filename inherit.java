
//base class 
class base {
    int x ; 
    int z ;

base (){
    this.x=0 ; 
     this.z=0;

}
base(int x,int z  ){
    this.x=x;
    this.z=z;
}





    void display(){
    System.out.println("calling from base :"+this.x);
    System.out.println("calling from base : "+this.z);
    }
}
//inherited class 
class inherit extends base {
    int y ;

    inherit (){}

    inherit (int x , int y , int z  ){
        super(x,z);

        this.y=y;


    }
void displayV2(){
    super.display(); 
    System.out.println("calling from inherited  :"+this.y);
}

public static void main(String[]args){
    inherit obj = new inherit (5,4,6);
    obj.displayV2();

}
}

