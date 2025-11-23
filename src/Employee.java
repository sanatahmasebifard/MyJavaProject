class Employee extends Person {
    private String employeeId;
    private String position;
    private double salary;
    private int hoursWorked;
    private static int employeeCounter = 1;

    public Employee(String name, String phoneNumber, String position, double salary) {
        super(name, phoneNumber);
        this.employeeId = "E" + String.format("%03d", employeeCounter++);
        this.position = position;
        this.salary = salary;
        this.hoursWorked = 0;
    }

    public void addHoursWorked(int hours) {
        this.hoursWorked += hours;
    }

    public double calculateSalary() {
        if (this.hoursWorked <= 160) {
            return this.salary;
        } else {
            int overtime = this.hoursWorked - 160;
            double overtimePay = this.salary / 160 * 1.5 * overtime;
            return this.salary + overtimePay;
        }
    }

    public String getEmployeeId() {
        return this.employeeId;
    }
    public String getPosition() {
        return this.position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public double getSalary() {
        return this.salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public int getHoursWorked() {
        return this.hoursWorked;
    }
    @Override
    public String getInfo() {
        return "ID: " + employeeId + ", Name: " + this.getName() + ", Phone: " + this.getPhoneNumber() + ", Position: " + this.position + ", HoursWorked: " + this.hoursWorked;
    }
}