package BuilderPatteren;

public class Student {
    private int age;
    private String name;
    private int gradYear;
    private String clgName;
    private boolean isPassedOut;
    private String phoneNumber;

    private Student(Builder builder){
        this.age=builder.age;
        this.name=builder.name;
        this.isPassedOut=builder.isPassedOut;
        this.clgName= builder.clgName;
        this.phoneNumber=builder.phoneNumber;
        this.gradYear= builder.gradYear;
    }
    public  int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return "student age "+age+" student name "+name+" year of passed out "+ gradYear +" college name "+clgName+" student phone number "+ phoneNumber +" is student passed out ? "+isPassedOut;
    }

    public static class  Builder{
        private int age;
        private String name;
        private int gradYear;
        private String clgName;
        private boolean isPassedOut;
        private String phoneNumber;
        public Builder setAge(int age){
            this.age=age;
            return this;
        }
        public Builder setName(String name){
            this.name=name;
            return this;
        }
        public Builder setGradYear(int gradYear){
            this.gradYear=gradYear;
            return this;
        }
        public Builder setClgName(String clgName){
            this.clgName=clgName;
            return this;
        }
        public Builder setPassedOut(boolean isPassedOut){
            this.isPassedOut=isPassedOut;
            return this;
        }
        public Builder setPhoneNumber(String phoneNumber){
            this.phoneNumber=phoneNumber;
            return this;
        }
        public Student build(){
            return new Student(this);
        }
    }

}
