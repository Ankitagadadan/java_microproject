
class Time {
    int hours;
    int minutes;

    // Default Constructor
    Time() {
        this.hours = 0;
        this.minutes = 0;
    }

    // Parameterized Constructor
    Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    // Object Method
    void display() {
        System.out.println(hours + " Hours " + minutes + " Minutes");
    }

    // Method Overloading 1: Adding two objects
    Time add(Time t) {
        int h = this.hours + t.hours;
        int m = this.minutes + t.minutes;

        h = h + m / 60;
        m = m % 60;

        return new Time(h, m);
    }

    // Method Overloading 2: Adding hours and minutes
    Time add(int h, int m) {
        int totalH = this.hours + h;
        int totalM = this.minutes + m;

        totalH = totalH + totalM / 60;
        totalM = totalM % 60;

        return new Time(totalH, totalM);
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating objects
        Time t1 = new Time(2, 45);
        Time t2 = new Time(3, 30);

        System.out.println("First Time:");
        t1.display();

        System.out.println("\nSecond Time:");
        t2.display();

        // Adding two Time objects
        Time t3 = t1.add(t2);

        System.out.println("\nAddition of Two Objects:");
        t3.display();

        // Adding hours and minutes
        Time t4 = t1.add(1, 40);

        System.out.println("\nAddition of Hours and Minutes:");
        t4.display();

        // Default Constructor
        Time t5 = new Time();

        System.out.println("\nDefault Constructor:");
        t5.display();
    }
}

/* output
First Time:
2 Hours 45 Minutes

Second Time:
3 Hours 30 Minutes

Addition of Two Objects:
6 Hours 15 Minutes

Addition of Hours and Minutes:
4 Hours 25 Minutes

Default Constructor:
0 Hours 0 Minutes

  */
