package car;

public class Car {

    private static int counter; //относится к самому классу

    private String color;
    private String model;


    public Car() { //когда мы будем создавать новые объекты у нас автоматически вызывается конструктор и счетчик будет увеличиваться на 1.
        //и мы просто будем подсчитывать колличество созданных нами машин
        counter++;
    }
    public static int getCounter() {
        return counter;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void drive(){
        System.out.println("Go!");
    }
    public void stop(){
        System.out.println("Stop!");
    }
    public String getInfo(){
        return "Информация. Цвет: " + color + "Модель:" + model;
    }
}
