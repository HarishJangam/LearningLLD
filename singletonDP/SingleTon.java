package singletonDP;

public class SingleTon {
    static SingleTon instance=null;
    private SingleTon(){

    }
//    Lazy Initialization
    public static SingleTon getInstance(){
        if(instance==null){
            instance= new SingleTon();
        }
        return instance;
    }
}
