package delivery;

public class Coordinates{
    private final int x;
    private final int y;

    public Coordinates(int x, int y){
        if ((x < 1 || x > 100) || (y < 1 || y > 100)){
            throw new IllegalArgumentException("Неверено введеные координаты.");
        }

        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public double distanceTo(Coordinates coord_user){
        int dx = this.x - coord_user.x;
        int dy = this.y - coord_user.y;

        return (Math.sqrt(dx * dx + dy * dy));
    }
}