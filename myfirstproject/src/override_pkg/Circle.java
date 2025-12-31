package override_pkg;

public class Circle  extends Shape{
    private float radius;
    public Circle(float r)
    {
        radius =r;
    }
    @Override
    public float area(){
         return  3.14f * radius * radius;
    }
}
