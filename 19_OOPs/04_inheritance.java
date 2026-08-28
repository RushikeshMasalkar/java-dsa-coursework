class inheritance {
    public static void main(String[] args) {
        horse h1 = new horse();
        h1.setcol();
        h1.eats();
        h1.breathe();
        h1.walk();
        System.out.println("Horse color: " + h1.color);

        fish f1 = new fish();
        f1.fins = 2;
        f1.swims();
        System.out.println("Fish fins: " + f1.fins);
    }
}
//base class////
class animal {
    String color;
    
    void eats(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breaths");
    }
}

//derived classes;
class horse extends animal{
    void walk(){
        System.out.println("walks on 4 legs");
    }
    void setcol(){
        this.color = "brown";
    }
}
class fish extends animal{
    int fins;
    
    void swims(){
        System.out.println("swims in water");
    }
}
