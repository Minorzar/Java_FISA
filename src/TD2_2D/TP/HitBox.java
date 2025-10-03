package TD2_2D.TP;

public class HitBox {
    int x, y;
    int width, height;

    public HitBox(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean intersect(HitBox anotherHitBox) {
        HitBox left = (this.x <= anotherHitBox.x) ? this : anotherHitBox;
        HitBox right = (left == this) ? anotherHitBox : this;

        int distanceX = right.x - left.x;
        boolean xOverlap = left.width > distanceX;

        HitBox top = (this.y <= anotherHitBox.y) ? this : anotherHitBox;
        HitBox bottom = (top == this) ? anotherHitBox : this;

        int distanceY = bottom.y - top.y;
        boolean yOverlap = top.height > distanceY;

        return xOverlap && yOverlap;
    }
}

