public class Main {
    public static void main(String[] args) {
        try {
            Laptop macbook = new Laptop.Builder()
                    .brand("Apple")
                    .model("MacBook Pro M3")
                    .ramSize(16)
                    .price(899990.0)
                    .build();

            System.out.println(macbook.toString());

            Laptop hp = new Laptop.Builder()
                    .brand("")
                    .model("Pavilion 15")
                    .ramSize(0)
                    .price(-1000)
                    .build();

            System.out.println(hp.toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
