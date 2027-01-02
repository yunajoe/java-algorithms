package programmers.level0;

public class Humidifier {

    // auto
    public int autoFunc(int humidity){
        if(humidity >=50){
            return 0;
        }
        else if(humidity >=40){
            return 1;
        }else if(humidity >=30){
            return 2;
        }else if(humidity >=20){
            return 3;
        }else if(humidity >=10){
            return 4;
        }
        return 5;
    }

    // target
    public int targetFunc(int humidity, int val_set){
       if(humidity < val_set){
           return 3;
       }
       return 1;
    }
    // minimum
    public int minimumFunc(int humidity, int val_set){
        if(humidity < val_set){
            return 1;
        }
        return 0;
    }

    public int humidifer(String mode_type, int humidity, int val_set){
        int answer = 0;
        if(mode_type.equals("auto")){
            answer = autoFunc(humidity);
        }else if(mode_type.equals("target")){
            answer = targetFunc(humidity, val_set);
        }else if(mode_type.equals("minimum")){
            answer = targetFunc(humidity, val_set);
        }
        return answer;
    }

}
