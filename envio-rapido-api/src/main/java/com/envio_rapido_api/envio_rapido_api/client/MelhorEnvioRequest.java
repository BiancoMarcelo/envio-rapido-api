package com.envio_rapido_api.envio_rapido_api.client;

import java.util.List;

public class MelhorEnvioRequest {

    private From from;
    private To to;
    private List<Product> products;
    private Options options;
    private String services;

    public static class From {
        private String postal_code;

        public From(String postal_code) {
            this.postal_code = postal_code;
        }

        public String getPostal_code() {
            return postal_code;
        }

        public void setPostal_code(String postal_code) {
            this.postal_code = postal_code;
        }
    }

    public static class To {
        private String postal_code;

        public To(String postal_code) {
            this.postal_code = postal_code;
        }

        public String getPostal_code() {
            return postal_code;
        }

        public void setPostal_code(String postal_code) {
            this.postal_code = postal_code;
        }
    }

    public static class Product {
        private Long id;
        private double width;
        private double height;
        private double length;
        private double weight;
        private double insurance_value;
        private int quantity;

        public Product(Long id, double width, double height, double length, double weight,
                       double insurance_value, int quantity) {
            this.id = id;
            this.width = width;
            this.height = height;
            this.length = length;
            this.weight = weight;
            this.insurance_value = insurance_value;
            this.quantity = quantity;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public double getWidth() {
            return width;
        }

        public void setWidth(double width) {
            this.width = width;
        }

        public double getHeight() {
            return height;
        }

        public void setHeight(double height) {
            this.height = height;
        }

        public double getLength() {
            return length;
        }

        public void setLength(double length) {
            this.length = length;
        }

        public double getWeight() {
            return weight;
        }

        public void setWeight(double weight) {
            this.weight = weight;
        }

        public double getInsurance_value() {
            return insurance_value;
        }

        public void setInsurance_value(double insurance_value) {
            this.insurance_value = insurance_value;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    public static class Options {
        private boolean receipt = false;
        private boolean own_hand = false;
        private boolean collect = false;

        public boolean isReceipt() {
            return receipt;
        }

        public void setReceipt(boolean receipt) {
            this.receipt = receipt;
        }

        public boolean isOwn_hand() {
            return own_hand;
        }

        public void setOwn_hand(boolean own_hand) {
            this.own_hand = own_hand;
        }

        public boolean isCollect() {
            return collect;
        }

        public void setCollect(boolean collect) {
            this.collect = collect;
        }

        public Options(boolean receipt, boolean own_hand, boolean collect) {
            this.receipt = receipt;
            this.own_hand = own_hand;
            this.collect = collect;
        }
    }

    public MelhorEnvioRequest(From from, To to, List<Product> products, Options options,
                              String services) {
        this.from = from;
        this.to = to;
        this.products = products;
        this.options = options;
        this.services = services;
    }

    public From getFrom() {
        return from;
    }

    public void setFrom(From from) {
        this.from = from;
    }

    public To getTo() {
        return to;
    }

    public void setTo(To to) {
        this.to = to;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public Options getOptions() {
        return options;
    }

    public void setOptions(Options options) {
        this.options = options;
    }

    public String getServices() {
        return services;
    }

    public void setServices(String services) {
        this.services = services;
    }
}