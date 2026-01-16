import java.util.Random;

public class Helpers {

    public static Integer randNumber(Integer number){
        Random generator = new Random();
        return generator.nextInt(number);
    }

    public static Integer randYear(){
        Random generator = new Random();
        return generator.nextInt(1990,2024);
    }

    public static Integer randMonth(){
        Random generator = new Random();
        return generator.nextInt(1,13);
    }

    public static Integer randDay(Integer month){
        Random generator = new Random();

        if(month == 2){
            return generator.nextInt(1,29);
        }else if(month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12){
            return generator.nextInt(1,32);
        }else{
            return generator.nextInt(1,31);
        }
    }

    public static Integer randCost(){
        Random generator = new Random();
        return generator.nextInt(10000,100001);
    }
}
