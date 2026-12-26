public enum Food {

    APPLE("fruit", 52),
    BANANA("fruit", 89),
    CARROT("vegetable", 41);

    private String fruitType;
    private int calories;

    Food(String fruitType, int calories) {
        this.fruitType = fruitType;
        this.calories = calories;
    }

    public String getFruitType(){
        return fruitType;
    }

    public int getCalories(){
        return calories;
    }
}