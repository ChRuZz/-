import java.awt.*;

public class ColorTurtle extends Turtle {
    protected Color color;
    public ColorTurtle(double x0, double y0, double a0, Color c){
        super(x0, y0, a0);
        this.color = c;
    }

    @Override
    public void goForward(double step) {
        setColor();
        super.goForward(step);
    }
    protected void setColor(){
        StdDraw.setPenColor(this.color);
    }
}
