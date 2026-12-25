// 680610779 ภัทรพล ธนรุจิวงศ์
public class HealthRecord {
    private int height ;
    private static final int MIN_PERMITTED_HEIGHT = 30 ;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT ;
    private static int counter = 0;       // นับจำนวนออบเจกต์
    private static double averageHeight;  // เก็บค่าส่วนสูงเฉลี่ย

    public HealthRecord(int height) {
        counter++;
        this.setHeight(height);
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        int previousHeight = this.height; // ถ้าเป็น 0 แปลว่ายังไม่เคยกำหนดค่า

        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        if (previousHeight == 0) {
            // ข้อมูลใหม่: y' = (y*n + x)/(n+1) โดย n = counter - 1
            averageHeight = (averageHeight * (counter - 1) + this.height) / counter;
        } else {
            // ข้อมูลเดิม: แทนค่าส่วนสูงเก่าในค่าเฉลี่ยด้วยค่าใหม่
            averageHeight += (double) (this.height - previousHeight) / counter;
        }
    }

    public static int getTallestHeight() {
        return tallestHeight ;
    }

    public static int getShortestHeight () {
        return shortestHeight ;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
}