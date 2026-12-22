public class Cylinder {
    private int radius = 1;
    private int height = 1;

    public double cylinderVolume(){

        double Pi = 3.14;

        double volume = Pi * (radius * radius) * height;

        return volume;
    }

    public void setRadius(int radius){
        if(radius > 0){
            this.radius = radius;
        }
    }

    public int getRadius(){
        return radius;
    }

    public void setHeight(int height){
        if(height > 0){
            this.height = height;
        }
    }

    public int getHeight(){
        return height;
    }


}
