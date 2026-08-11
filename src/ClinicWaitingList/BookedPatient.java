package ClinicWaitingList;

public class BookedPatient implements ATTENDABLE{




    public BookedPatient(String name, int age, String slotTime) {
        setName(name);
        setAge(age);
        this.slotTime = slotTime;
    }


    @Override
    public void printAllInfo() {

    }

    @Override
    public String getPriority() {
        return "booked";
    }

    @Override
    public int getWaitMinutes() {
        return 10;
    }

    private String name;
    private Integer age;
    private String slotTime;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        if ( name != null && !name.trim().isEmpty()) {
            this.name = name;
        }else {
            IO.println("Name is required.");
        }
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            IO.println("Invalid age.");
        }
    }


        public String getSlotTime () {
            return slotTime;
        }

        public void setSlotTime (String slotTime){
            this.slotTime = slotTime;
        }
    }