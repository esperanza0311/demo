public class StaticLifetime{
    static int static_variable_counter=0;
    public void incrementcounter(){
        static_variable_counter++;
        System.out.println("The last value of the variable is "+static_variable_counter);
    }

   public static void main(String[] args){
        StaticLifetime obj= new StaticLifetime();
        obj.incrementcounter();
        StaticLifetime object= new StaticLifetime();
        object.incrementcounter();
   }
}