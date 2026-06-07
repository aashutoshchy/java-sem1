package Workshop;
class Box {
    double width, height, depth;

    Box(double length) {
        this.width = length;
        this.height = length;
        this.depth = length;
    }

    Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    Box() {
        this.width = 10;
        this.height = 12;
        this.depth = 8;
    }

    void getVolume() {
        double volume = width * height * depth;
        System.out.println("Volume = " + volume);
    }

    public static void main(String[] args) {
        Box cube = new Box(5);
        System.out.print("Cube: ");
        cube.getVolume();

        Box cuboid = new Box(4, 5, 6);
        System.out.print("Cuboid: ");
        cuboid.getVolume();

        Box defaultBox = new Box();
        System.out.print("Default Box: ");
        defaultBox.getVolume();
    }
}