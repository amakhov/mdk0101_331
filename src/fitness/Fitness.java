package fitness;

import fitness.enums.TypeSubscription;

import java.time.LocalTime;

public class Fitness {
    int gymIndx = 0;
    int swimPoolIndx = 0;
    int groupExercizeIndx = 0;



    Client[] gym = new Client[50];
    Client[] swimPool = new Client[20];
    Client[] groupExercize = new Client[10];

    static LocalTime startWork = LocalTime.of(6,00);
    static LocalTime finishWork = LocalTime.of(23,59);

    public boolean isDayTime(LocalTime time) {
        if (time.isAfter(LocalTime.of(10,0)) && time.isBefore(LocalTime.of(17,00))) {
            return true;
        } else {return  false;}
    }

    public boolean isWorkTime(LocalTime time) {
        if (time.isAfter(startWork) && time.isBefore(finishWork)) {
            return true;
        } else {return  false;}
    }

    public void addGym(Client client, LocalTime time) {
        if (client.getSubs().getAbon() == TypeSubscription.FULLTIME && isWorkTime(time)) {
            gym[gymIndx] = client;
        } else if (isDayTime(time)) {
            gym[gymIndx] = client;
        } else {
            System.out.println("Failed add " + client.getName());
        }
    }
    public void addSwimPool(Client client, LocalTime time) {
         if (client.getSubs().getAbon() == TypeSubscription.DAYTIME && isDayTime(time)) {
            swimPool[swimPoolIndx] = client;
        } else if (client.getSubs().getAbon() == TypeSubscription.FULLTIME && isWorkTime(time)) {
            swimPool[swimPoolIndx] = client;
        } else {
             System.out.println("Failed add " + client.getName());
        }
    }
    public void addGroupExcersize(Client client, LocalTime time) {
        if (client.getSubs().getAbon() == TypeSubscription.FULLTIME && isWorkTime(time)) {
            groupExercize[groupExercizeIndx] = client;
        } else {
            System.out.println("Failed add " + client.getName());
        }
    }

}
