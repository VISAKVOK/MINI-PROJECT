package exercise.CRUD;

import lombok.*;

    @Setter
    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @ToString
    public class Product {

        private static int nextId = 1;
        private Integer id;
        private String name;
        private Double price;

        public Product(String name , double price){
            this.id = nextId++;
            this.name = name;
            this.price = price;

        }
    }

