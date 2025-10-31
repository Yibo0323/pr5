public class MovableRectangle implements Movable {
    MovablePoint topLeft;
    MovablePoint bottomRight;

    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        this.topLeft = new MovablePoint(x1, y1, xSpeed, ySpeed);
        this.bottomRight = new MovablePoint(x2, y2, xSpeed, ySpeed);
        ensureSameSpeed();
    }

    private void ensureSameSpeed() {
        if (topLeft.xSpeed != bottomRight.xSpeed || topLeft.ySpeed != bottomRight.ySpeed) {
            throw new IllegalArgumentException("Speeds must be equal for both points");
        }
    }

    @Override public void moveUp()    { ensureSameSpeed(); topLeft.moveUp(); bottomRight.moveUp(); }
    @Override public void moveDown()  { ensureSameSpeed(); topLeft.moveDown(); bottomRight.moveDown(); }
    @Override public void moveLeft()  { ensureSameSpeed(); topLeft.moveLeft(); bottomRight.moveLeft(); }
    @Override public void moveRight() { ensureSameSpeed(); topLeft.moveRight(); bottomRight.moveRight(); }

    @Override public String toString() {
        return "MovableRectangle{topLeft=" + topLeft + ", bottomRight=" + bottomRight + "}";
    }
}
