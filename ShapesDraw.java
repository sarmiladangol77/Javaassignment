abstract class ShapeDraws {
    public abstract void draw();
}



class Circles extends ShapeDraws {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Squares extends ShapeDraws {

    public void draw() {
        System.out.println("Drawing Square");
    }
}

class Triangle extends ShapeDraws {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}public class ShapesDraw {
    public static void main(String[]args){
        ShapeDraws c = new Circles ();
        ShapeDraws s = new Squares();
        ShapeDraws t = new Triangle();
        t.draw();
        c.draw();
        s.draw();

    }
}
