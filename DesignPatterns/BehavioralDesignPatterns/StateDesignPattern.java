package DesignPatterns.BehavioralDesignPatterns;

interface TrafficLightState {
    public void next(TrafficLightContext context);
    public String getColor();
}

class Red implements TrafficLightState {
    private String color;
    public Red() {
        this.color = "Red";
    }

    @Override
    public void next(TrafficLightContext context) {
        context.setState(new Yellow());
    }   

    public String getColor() {
        return color;
    }
}

class Yellow implements TrafficLightState {
    private String color;
    public Yellow() {
        this.color = "Yellow";
    }

    @Override
    public void next(TrafficLightContext context) {
        context.setState(new Green());
    }   

    public String getColor() {
        return color;
    }
}

class Green implements TrafficLightState {
    private String color;
    public Green() {
        this.color = "Green";
    }

    @Override
    public void next(TrafficLightContext context) {
        context.setState(new Red());
    }   

    public String getColor() {
        return color;
    }
}

class TrafficLightContext {
    TrafficLightState currentState;
    TrafficLightContext(TrafficLightState initialState) {
        currentState = initialState;
    }

    void change() {
        currentState.next(this);
    }
 
    void setState(TrafficLightState state) {
        currentState = state;
    }

    public void getColor() {
        System.out.println(currentState.getColor());
    }
}

public class StateDesignPattern {
    public static void main(String[] args) {
        TrafficLightContext context = new TrafficLightContext(new Red());
        context.getColor();
        context.change();
        context.getColor();
        context.change();
        context.getColor();
    }
}
