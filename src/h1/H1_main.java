package h1;

public class H1_main {
    public static void main(String[] args) {
    int zone=4;
    double price=5;


    switch(zone){
        case 1:
            System.out.println("Preis ist 2,00€");
            break;
        case 2:
            System.out.println("Preis ist 2,35€");
            break;
        case 3:
            System.out.println("Preis ist 2,85€");
            break;
        case 4:
            System.out.println("Preis ist 2,85€");
            break;
        case 5:
            System.out.println("Preis ist 3,55€");
            break;
        default:
            System.out.println("Preis ist 4,00€");
            break;
    }
    System.out.println("Für die Zone:"+zone);
    }
}
