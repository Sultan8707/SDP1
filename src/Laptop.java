public final class Laptop {
    private final String brand;
    private final String model;
    private final int ramSize;
    private final double price;

    private Laptop(Builder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.ramSize = builder.ramSize;
        this.price = builder.price;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getRamSize() { return ramSize; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Laptop: " + brand + " " + model +
                " with " + ramSize + "GB RAM " +
                " Price = " + price;
    }

    public static class Builder {
        private String brand;
        private String model;
        private int ramSize;
        private double price;

        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder model(String model) {
            this.model = model;
            return this;
        }

        public Builder ramSize(int ramSize) {
            this.ramSize = ramSize;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        private void validate() throws Exception {
            if (brand == null || brand.isBlank()) {
                throw new Exception("Brand cannot be empty");
            }
            if (model == null || model.isBlank()) {
                throw new Exception("Model cannot be empty");
            }
            if (ramSize <= 0) {
                throw new Exception("RAM size must be positive");
            }
            if (price <= 0) {
                throw new Exception("Price must be positive");
            }
        }

        public Laptop build() throws Exception {
            validate();
            return new Laptop(this);
        }
    }
}
