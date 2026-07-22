public class Box {
    double width;
    double height;
    double depth;
    Box(){
        System.out.println("Constructiong a Box");
        width=10.0;
        height=10.0;
        depth=10.0;
    }
    double volume(){
        return width*height*depth;
    }
    public static void main(String[] args){
        Box b1 = new Box();
        System.out.println("Volume of the box is:"+b1.volume());
    }
    
}
