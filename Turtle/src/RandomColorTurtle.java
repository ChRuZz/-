import java.awt.*;
public class RandomColorTurtle extends ColorTurtle{
    private Color color;
    public RandomColorTurtle(double x0, double y0, double a0, Color c){
        super(x0,y0,a0,c);
    }

    @Override

    protected void setColor(){
        int r =color.getRed();
        int g = (int)(Math.random()*255);
        int b = (int)(Math.random()*255);
        StdDraw.setPenColor(r,g,b);
    }
}
