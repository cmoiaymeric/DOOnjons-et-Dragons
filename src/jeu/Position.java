package jeu;

public class Position {
    public int x;
    public int y;

    public Position() {
        this(0,0);
    }

    public Position(int X, int Y) {
        x=X;
        y=Y;
    }

    public Position(Position autre) {
        x=autre.x;
        y=autre.y;
    }

    public int distanceEntre(Position autre) {
        int distX = (autre.x-x);
        int distY = (autre.y-y);
        distX = distX >= 0 ? distX : -distX;
        distY = distY >= 0 ? distY : -distY;
        return Math.max(distX,distY);
    }
    public boolean equals(Position autre) {
        return x==autre.x && y== autre.y;
    }

    public Position (String input) {
        this(input.charAt(0) - 64, Integer.parseInt(input.substring(1)));
    }
    public String toCoordonnees() {
        return ((char)(x+64))+""+y;
    }

    @Override
    public String toString() {
        return toCoordonnees();
    }
}
