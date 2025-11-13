class Continent{
    String continent_name;
    Continent(String continent_name){
        this.continent_name=continent_name;
    }

    void showContinent(){
        System.out.println("Continent: "+continent_name);
    }
}

class Country extends Continent{
    String country_name;
    Country(String country_name,String continent_name){
        super(continent_name);
        this.country_name=country_name;
    }

    void showCountry(){
        System.out.println("Country: "+continent_name);
    }
}

class State extends Country{
    String state_name;
    String place_name;

    State(String continent_name, String country_name, String state_name, String place_name) {
        super(continent_name, country_name); // call parent constructor
        this.state_name = state_name;
        this.place_name = place_name;
    }

    void showDetails(){
        System.out.println("Place: " + place_name);
        System.out.println("State: " + state_name);
        System.out.println("Country: " + country_name);
        System.out.println("Continent: " + continent_name);
    }

}

public class SetA01{
    public static void main(String arg[]){
        State s= new State("Asia","India","Maharashtra","Sangamner");
        s.showDetails();
    }
}