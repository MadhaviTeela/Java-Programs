import java.util.Date;

class Student {
    String name;
    String gender;
    Date checkInDate;
    Date checkOutDate;
    int roomNumber;

    public Student(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getNumberOfDaysStayed() {
        long millisecondsPerDay = 24 * 60 * 60 * 1000; // 1 day = 24 hours * 60 minutes * 60 seconds * 1000 milliseconds
        long difference = checkOutDate.getTime() - checkInDate.getTime();
        return (int) (difference / millisecondsPerDay);
    }

    public int calculateBill() {
        int numberOfDaysStayed = getNumberOfDaysStayed();
        return numberOfDaysStayed * 300;
    }

    public String toString() {
        return "Name: " + name + "\nGender: " + gender + "\nRoom Number: " + roomNumber;
    }
}

class Hostel {
    Room[] girlsRooms;
    Room[] boysRooms;

    public Hostel() {
        girlsRooms = new Room[5];
        boysRooms = new Room[5];
        for (int i = 0; i < 5; i++) {
            girlsRooms[i] = new Room(5);
            boysRooms[i] = new Room(4);
        }
    }

    public void allocateRoom(Student student) {
        Room[] rooms = student.gender.equalsIgnoreCase("female") ? girlsRooms : boysRooms;

        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].isVacant()) {
                rooms[i].addStudent(student);
                student.setRoomNumber(i + 1);
                student.setCheckInDate(new Date());
                System.out.println("Room allocated successfully. Details:\n" + student);
                return;
            }
        }

        System.out.println("No vacant rooms available.");
    }

    public void deallocateRoom(Student student) {
        Room[] rooms = student.gender.equalsIgnoreCase("female") ? girlsRooms : boysRooms;
        int roomNumber = student.roomNumber - 1;

        if (roomNumber >= 0 && roomNumber < rooms.length && rooms[roomNumber].containsStudent(student)) {
            rooms[roomNumber].removeStudent(student);
            student.setCheckOutDate(new Date());
            System.out.println("Room deallocated successfully. Details:\n" + student);
        } else {
            System.out.println("Invalid room or student details.");
        }
    }
} 

class Room {
    private Student[] students;
    private int capacity;

    public Room(int capacity) {
        this.capacity = capacity;
        students = new Student[capacity];
    }

    public boolean isVacant() {
        return students[capacity - 1] == null;
    }

    public boolean containsStudent(Student student) {
        for (int i = 0; i < capacity; i++) {
            if (students[i] == student) {
                return true;
            }
        }
        return false;
    }

    public void addStudent(Student student) {
        for (int i = 0; i < capacity; i++) {
            if (students[i] == null) {
                students[i
