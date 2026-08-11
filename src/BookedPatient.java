public class BookedPatient {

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